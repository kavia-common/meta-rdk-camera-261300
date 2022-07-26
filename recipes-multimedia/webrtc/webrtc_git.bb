SUMMARY = "This recipes is used to compile and install webrtc component"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ad296492125bc71530d06234d9bfebe0"

SRCREV = "e49b2a0cca1d600756df3bdbc327da0768bc134c"

SRC_URI = "git://github.com/rdkcteam/openwebrtc-m72;protocol=https;name=webrtc \
           file://patches \
           file://patches/0001_openwebrtc.patch \
           file://patches/0002_openwebrtc_time_out_issue.patch \
           file://patches/72_camera.patch \
           file://patches/72_Server.patch \
           file://patches/h264patch1.patch \
           file://patches/h264patch2.patch \
          "

S = "${WORKDIR}/git/"

DEPENDS = "at-spi2-atk opencv gtk+3"

inherit pythonnative pkgconfig python3native

GN_ARGS = " \
    is_debug=false \
    target_os="linux" \
    v8_target_cpu="arm" \
    rtc_libvpx_build_vp9=false \
    target_sysroot="${WORKDIR}/recipe-sysroot" \
    rtc_use_h264=true \
    rtc_build_opus=false \
    rtc_include_opus=false \
    arm_use_neon=false \
    arm_optionally_use_neon=false \
    libyuv_use_neon=false \
    rtc_include_tests=false \
    build_libsrtp_tests=false \
    rtc_include_pulse_audio=false \
    rtc_build_with_neon=false \
    is_clang=false \
    treat_warnings_as_errors=false \
    arm_fpu="vfpv4" \
    rtc_enable_protobuf=false \
    use_custom_libcxx=false \
    rtc_use_metal_rendering=true \
    rtc_use_x11=false \
    arm_float_abi="hard" \
    custom_toolchain="//build/toolchain/cros:target" \
    target_cpu="arm" \
    cros_target_cc="${CC}" \
    cros_target_cxx="${CXX}" \
    cros_target_ld="${CXX}" \
    cros_target_ar="${AR}" \
    cros_target_readelf="readelf" \
    cros_target_nm="${NM}" \
    cros_target_extra_cflags="${CFLAGS}" \
    cros_target_extra_cppflags="${CPPFLAGS}" \
    cros_target_extra_cxxflags="${CXXFLAGS}" \
    cros_target_extra_ldflags="${LDFLAGS}" \  
"

do_configure() {

    export PATH=$PATH:${S}third_party/depot_tools
    export PATH=$PATH:${WORKDIR}/recipe-sysroot-native/usr/include/
    export PATH=$PATH:${WORKDIR}/recipe-sysroot/usr/include/
    mkdir -p ${S}/out/
}

do_compile() {
    export PATH=$PATH:${S}third_party/depot_tools
    export PATH=$PATH:${WORKDIR}/recipe-sysroot-native/usr/include/
    export PATH=$PATH:${WORKDIR}/recipe-sysroot

    gn gen out/Default --args='${GN_ARGS}'
    ninja -C ${S}/out/Default/
}

do_install() {

    export PATH=$PATH:${S}/third_party/depot_tools
    install -d ${D}${bindir}
    install -m 0755 ${S}out/Default/peerconnection_server ${D}${bindir}
    install -m 0755 ${S}out/Default/peerconnection_client ${D}${bindir}
    cp -prf ${S}out/Default/peerconnection_server ${D}${bindir}
    cp -prf ${S}out/Default/peerconnection_client ${D}${bindir}
}


FILES_${PN} += "/usr/bin/"
FILES_${PN} += "${bindir}/peerconnection_server"
FILES_${PN} += "${bindir}/peerconnection_client"
FILES_${PN} += "${bindir}/content/*"
INSANE_SKIP_${PN} += "ldflags"

