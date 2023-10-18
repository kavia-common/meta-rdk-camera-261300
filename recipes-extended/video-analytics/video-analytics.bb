SUMMARY = "This recipes is used to compile and video-analytics component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7bf031bee558bf4e8f06f158534955ef"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/video-analytics/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=video-analytics;destsuffix=git/ \
          "
SRC_URI += "file://Makefileva.diff"

SRCREV_video-analytics = "${AUTOREV}"
SRCREV_FORMAT = "video-analytics_XCV"

S = "${WORKDIR}/git/"

do_compile() {
    export B=${B}
    export PROJ_INSTALL=${D}/
    export STAGING_DIR_TARGET=${STAGING_DIR_TARGET}
    export OEM="Sercomm"
    export RDK_PROJECT_ROOT_PATH=${S}/
    export PLATFORM_BREAKPAD_BINARY=${STAGING_DIR_TARGET}/prebuilts/breakpad-prebuilts/x64/dump_syms
    export PLATFORM_SYMBOL_PATH=${STAGING_DIR_TARGET}/sdk/fsroot/syms
    export ENABLE_XSTREAMER=true
    export RDK_SOURCE_PATH=${S}/

    # build Test-Harness Phase 1
    export BUILD_PHASE_I=no

    # build Test-Harness Phase 2
    export BUILD_PHASE_II=yes

    #build xvision process set SUPPORT_XCV_PROCESS to yes
    export SUPPORT_XCV_PROCESS=yes

    #build xvision with test harness
    export TEST_HARNESS=no

    echo "Enabling delivery detection by default for DBC"
    export ENABLE_OBJ_DETECTION=true

    export RELEASE_TARGET_XVD=xvisiond
    export RELEASE_TARGET_LIBANALYTICS=libAnalytics_Comcast.so
    echo -n "!!!!!! Start video-analytics....... !!!!!!"
    echo
    set -e

    cd ${RDK_SOURCE_PATH}

    cd ${S}/
    make clean
    make all

    #build xvision with test harness
    export TEST_HARNESS=yes
    export RELEASE_TARGET_XVD=xvisiond_TH
    export RELEASE_TARGET_LIBANALYTICS=libAnalytics_Comcast_TH.so
    set -e

    cd ${S}/xvision
    make clean
    make all
}

do_install() {
    install -d ${D}${prefix}/local/bin/ ${D}${libdir}/
    cp -rvf ${S}/imagetools/rdkc_snapshooter ${D}${prefix}/local/bin/
    cp -rvf ${S}/imagetools/libimagetools.so ${D}${libdir}/
    cp -rvf ${S}/xvision/xvisiond ${D}${prefix}/local/bin/
    cp -rvf ${S}/xvision/xvisiond_TH ${D}${prefix}/local/bin/
    cp -rvf ${S}/src/libvideoanalytics.so ${D}${libdir}/
    cp -rvf ${S}/xvision/libAnalytics_Comcast.so ${D}${libdir}/
    cp -rvf ${S}/xvision/libAnalytics_Comcast_TH.so ${D}${libdir}/
    cp -rvf ${S}/test-harness/Phase_II/src/libtestharness.so ${D}${libdir}/

    install -d ${D}${sysconfdir}/model
    if [ -f "${S}/xvision/data/Device.X_RDKCENTRAL-COM_Camera.MotionDetection.RegionControl.json" ]; then
        cp -R ${S}/xvision/data/*.json  ${D}${sysconfdir}/model
    fi

    install -d ${D}/video-analytics/imagetools/
    cp -a ${S}/imagetools/*.h ${D}/video-analytics/imagetools/
}

FILES_${PN} += "${prefix}/local/bin/*"

ALLOW_EMPTY_${PN} = "1"

