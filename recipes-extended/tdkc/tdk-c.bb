# ============================================================================
# RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2020 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "Test Development Kit for RDKC stack"
SECTION = "console/utils"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRCREV_tdkc = "${AUTOREV}"
PV = "${RDK_RELEASE}+git${SRCPV}"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/rdkc/tdkc/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git;name=tdkc"

S = "${WORKDIR}/git"

DEPENDS += "jsoncpp jsonrpc"

RDEPENDS_${PN} = "bash sysstat"

tdkdir = "/opt/TDK"

inherit autotools systemd

# Until the TDK scripts change, we have to manually install in ${localstatedir}/TDK
do_install_append () {
    install -d ${D}${tdkdir}
    install -d ${D}${systemd_unitdir}/system ${D}${bindir}
    install -D -p -m 755 ${D}${bindir}/TDK_version.txt ${D}/
    install -D -p -m 755 ${D}${bindir}/runSysStat.sh ${D}${tdkdir}
    install -D -p -m 755 ${D}${bindir}/RemoveLogs.sh ${D}${tdkdir}
    install -D -p -m 755 ${D}${bindir}/file_copy.sh ${D}${tdkdir}
    install -D -p -m 755 ${S}/agent/scripts/*.sh ${D}${tdkdir}

    install -m 0644 ${S}/tdk.service ${D}${systemd_unitdir}/system/tdk.service

    rm ${D}${bindir}/runSysStat.sh
    rm ${D}${bindir}/RemoveLogs.sh
    rm ${D}${bindir}/file_copy.sh
    rm ${D}${bindir}/TDK_version.txt
}

SYSTEMD_SERVICE_${PN} = "tdk.service"

FILES_${PN} = " \
    ${localstatedir}/TDK/* \
    ${localstatedir}/TDK/libs/* \
    ${localstatedir}/TDK/scripts/* \
    ${bindir}/ \
    ${libdir}/*.so* \
    ${tdkdir}/* \
    /TDK_version.txt \
"
FILES_${PN}-dbg = " \
    ${localstatedir}/TDK/.debug \
    ${localstatedir}/TDK/libs/.debug \
    ${localstatedir}/TDK/scripts/.debug \
    ${prefix}/src/debug \
    ${bindir}/.debug \
    ${libdir}/.debug \
    ${tdkdir}/.debug \
"
