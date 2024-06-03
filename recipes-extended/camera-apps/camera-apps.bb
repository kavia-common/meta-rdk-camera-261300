SUMMARY = "This recipes is used to compile and camera-apps component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1044e5dc5b642dd895090f7f57fc3e6c"

SRC_URI = "${RDK_GENERIC_ROOT_GIT}/camera-apps/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=camera-apps"
SRC_URI += "git://${RDK_GIT}/rdk/components/generic/camera-apps/configs/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git/config;name=config \
           "
SRCREV_camera-apps = "${AUTOREV}"
SRCREV_config = "${AUTOREV}"
SRCREV_FORMAT = "camera-apps_config_ledmgr"

S = "${WORKDIR}/git"
DEPENDS_append = " rdk-logger  camera-hal httpclients-utility sysapps mongoose rbus telemetry"

do_install_append() {
    install -d ${D}${sysconfdir}/model ${D}${prefix}/local/bin/
    if [ -f "${S}/config/audio_aac.conf" ]; then
        cp -R ${S}/config/audio_aac.conf ${D}${sysconfdir}
    fi

    if [ -f "${S}/config/audio_pcm.conf" ]; then
        cp -R ${S}/config/audio_pcm.conf ${D}${sysconfdir}
    fi
    cp -R ${S}/data/*.json  ${D}${sysconfdir}/model

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

