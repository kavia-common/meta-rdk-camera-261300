#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install cvr  component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=227fbf780b00d64b7b6c38c36b170b12"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/cvr/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=cvr \
           file://CMakeLists.txt \
           file://upload \
           file://polling \
           file://core \
           file://kvs \
           file://cvr_upload.patch \
           file://cvr_polling.patch \
           file://cvr_core.patch \
           file://cvr_kvs.patch \
          "
SRCREV_cvr = "${AUTOREV}"
SRCREV_FORMAT = "cvr"

DEPENDS = "plugins configmgr libsyswrapper"
RDEPENDS_${PN} += "libsyswrapper"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/upload/CMakeLists.txt ${S}/legacy/upload/
cp ${WORKDIR}/polling/CMakeLists.txt ${S}/polling/
cp ${WORKDIR}/core/CMakeLists.txt ${S}/legacy/core/
cp ${WORKDIR}/kvs/CMakeLists.txt ${S}/kvs/clipupload
cp ${WORKDIR}/kvs/upload/CMakeLists.txt ${S}/kvs/clipupload/upload/
cp ${WORKDIR}/kvs/core/CMakeLists.txt ${S}/kvs/clipupload/core/

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"
