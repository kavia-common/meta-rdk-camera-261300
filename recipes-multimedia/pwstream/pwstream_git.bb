SUMMARY = "This recipes is used to compile and install pwstream component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ec335241d7ef1ddd9c175a60df3fdb98"
#LICENSE = "CLOSED"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/pwstream;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=pwstream \
          "

SRCREV_pwstream = "${AUTOREV}"
SRCREV_FORMAT = "pwstream"

DEPENDS = "pipewire rdk-logger"

S = "${WORKDIR}/git"

inherit cmake coverity

TARGET_CFLAGS += " \
    -I${STAGING_INCDIR} \
    -I${STAGING_INCDIR}/spa-0.2 \
    -I${STAGING_INCDIR}/pipewire-0.3 \
    "

TARGET_CFLAGS_append_rpi += "-DPLATFORM_RPI"

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"
