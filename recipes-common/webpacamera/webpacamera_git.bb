#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install Webpa Camera component"

LICENSE = "CLOSED"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/webpa-camera/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=webpacamera;destsuffix=git/webpacamera \
           git://${RDK_GIT}/rdk/components/cpc/webpa/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=webpa;destsuffix=git/webpacore \
           file://CMakeLists.txt \
	   file://webpacamera \
          "

SRCREV_webpacamera = "${AUTOREV}"
SRCREV_FORMAT = "webpacamera"

SRCREV_webpa = "${AUTOREV}"
SRCREV_FORMAT = "webpa"

DEPENDS = "rtmessage libparodus nopoll wdmp-c configmgr breakpad-wrapper libsyswrapper"
RDEPENDS_${PN} += "libsyswrapper"

S = "${WORKDIR}/git"

TARGET_CFLAGS_append = " \ 
    -I${STAGING_INCDIR} \
    -I${STAGING_INCDIR}/libparodus \
    -I${STAGING_INCDIR}/nopoll \
    -I${STAGING_INCDIR}/wdmp-c \
    -I${STAGING_INCDIR}/dataProvider \
    -I${STAGING_INCDIR}/trower-base64 \
    " 

do_configure_prepend() {
cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/webpacamera/CMakeLists.txt ${S}/webpacamera/
}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"
INSANE_SKIP_${PN} += "build-deps"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1" 

TARGET_CFLAGS_append_rpi += "-DWEBPACAMERA_PLATFORM_RPI"
