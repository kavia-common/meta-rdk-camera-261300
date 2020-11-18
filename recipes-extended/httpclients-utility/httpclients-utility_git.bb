#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install utility component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/rdkc/httpClients/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=utility \
	   file://CMakeLists.txt \
	   file://sysUtils \
           file://httpclient \
           file://RFCConfig \
           file://dynamicLogging \
       file://misc \
	  "

SRCREV_utility = "${AUTOREV}"
SRCREV_FORMAT = "utility"

DEPENDS = "curl rdk-logger rtmessage"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/sysUtils/CMakeLists.txt ${S}/sysUtils/
cp ${WORKDIR}/httpclient/CMakeLists.txt ${S}/httpclient/
cp ${WORKDIR}/RFCConfig/CMakeLists.txt ${S}/RFCConfig/
cp ${WORKDIR}/dynamicLogging/CMakeLists.txt ${S}/dynamicLogging/
cp ${WORKDIR}/dynamicLogging/util/CMakeLists.txt ${S}/dynamicLogging/util/
cp ${WORKDIR}/misc/CMakeLists.txt ${S}/misc/

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

