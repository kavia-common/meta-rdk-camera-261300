SUMMARY = "This recipes is used to compile and install media-session component"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=647cfa0f759d97b208bfb5c1eb912071"

#SRCREV = "297965244f074a93ceb23d6794439065d328a73e"
SRCREV = "${AUTOREV}"

SRC_URI = "git://gitlab.freedesktop.org/pipewire/media-session.git;protocol=https \
	   file://media-session-meson.patch \
           "

S = "${WORKDIR}/git"

DEPENDS = "pipewire"

inherit ${@bb.utils.contains('DISTRO_FEATURES', 'dunfell', 'meson pkgconfig python3native', '', d)}

FILES_${PN} += "/usr/*"
