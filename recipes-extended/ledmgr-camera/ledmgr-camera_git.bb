SUMMARY = "This recipes is used to compile and install ledmgr for camera component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/ledmgr;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=ledmgr \
           file://CMakeLists.txt \
          "

SRCREV_ledmgr = "${AUTOREV}"
SRCREV_FORMAT = "ledmgr"

DEPENDS = "httpclients-utility"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"
