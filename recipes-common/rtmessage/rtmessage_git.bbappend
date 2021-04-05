FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI += "file://rtmessage.patch;apply=no \
            file://rtrouted.conf \
           "

# we need to patch to code for RPi camera
do_rpi_patches() {
    cd ${S}
    if [ ! -e patch_applied ]; then
        bbnote "Patching rtmessage.patch"
        patch -p1 < ${WORKDIR}/rtmessage.patch
        touch patch_applied
    fi
}
addtask rpi_patches after do_unpack before do_compile

EXTRA_OECMAKE += "-DBUILD_DATAPROVIDER_LIB=ON"

do_install_append() {
install -Dm755 ${WORKDIR}/rtrouted.conf ${D}/etc/rtrouted.conf
}

