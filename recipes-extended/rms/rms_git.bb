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

SRC_URI = "git://${RDK_GIT}/rdk/components/cpc/ems/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=rms \
	   file://CMakeLists.txt \
	   file://sources \
	   file://common.patch \
	   file://thelib.patch \
	   file://rdkcmediaserver.patch \
	  "

SRCREV_rms = "${AUTOREV}"
SRCREV_FORMAT = "rms"

DEPENDS = "openssl luadev tinyxml usrsctplib httpclients-utility plugins"

S = "${WORKDIR}/git"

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

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"
INSANE_SKIP_${PN} += "build-deps"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DRPI_BUILD"

do_install_append() {
    cp -r ${S}/builders/make2/CCdist/rms/config ${D}${bindir}/rms/config
}

