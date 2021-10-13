SUMMARY = "This recipes is used to compile and install configmgr component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/configMgr;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=configmgr \
           file://CMakeLists.txt \
          "

DEPENDS = "httpclients-utility"

SRCREV_configmgr = "${AUTOREV}"
SRCREV_FORMAT = "configmgr"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DCONFIGMGR_PLATFORM_RPI"
