
FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

S = "${WORKDIR}/cmake-${PV}"

SRC_URI += "file://avoid-try_run.patch \
"
