#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install rms component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=d44c2a6e9343315acae75e4bb8d4d86d"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/rms;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=rms \
	   file://CMakeLists.txt \
	   file://sources \
	   file://rms.patch;apply=no \
	  "

SRCREV_rms = "${AUTOREV}"
SRCREV_FORMAT = "rms"

DEPENDS = "openssl luadev tinyxml usrsctplib httpclients-utility plugins"

S = "${WORKDIR}/git"

TARGET_CFLAGS_append = "-fpermissive"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/sources/common/CMakeLists.txt ${S}/sources/common/
cp ${WORKDIR}/sources/thelib/CMakeLists.txt ${S}/sources/thelib/
cp ${WORKDIR}/sources/applications/CMakeLists.txt ${S}/sources/applications/
cp ${WORKDIR}/sources/applications/lminterface/CMakeLists.txt ${S}/sources/applications/lminterface/
cp ${WORKDIR}/sources/applications/rdkcrouter/CMakeLists.txt ${S}/sources/applications/rdkcrouter/
cp ${WORKDIR}/sources/rdkcmediaserver/CMakeLists.txt ${S}/sources/rdkcmediaserver/
cp ${WORKDIR}/sources/tests/CMakeLists.txt ${S}/sources/tests/
cp ${WORKDIR}/sources/hlstool/CMakeLists.txt ${S}/sources/hlstool/
cp ${WORKDIR}/sources/mp4writer/CMakeLists.txt ${S}/sources/mp4writer/
cp ${WORKDIR}/sources/v4l2dumper/CMakeLists.txt ${S}/sources/v4l2dumper/
}

do_configure_prepend_rpi() {
cp ${WORKDIR}/sources/thelib/gst_rmsframe.h ${S}/sources/thelib/include/api3rdparty/
cp ${WORKDIR}/sources/thelib/gst_rmsframe.cpp ${S}/sources/thelib/src/api3rdparty/
}

do_rms_patches() {
    cd ${S}
    if [ ! -e patch_applied ]; then
        patch -p1 < ${WORKDIR}/rms.patch
        touch patch_applied
    fi
}

addtask rms_patches after do_unpack before do_compile

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"
INSANE_SKIP_${PN} += "build-deps"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DRMS_PLATFORM_RPI"

do_install_append() {
    cp -r ${S}/builders/make2/CCdist/rms/config ${D}${prefix}/local/rms/config
}

