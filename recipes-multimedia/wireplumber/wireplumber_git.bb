SUMMARY = "This recipes is used to compile and install wireplumber component"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=17d1fe479cdec331eecbc65d26bc7e77"

SRCREV = "80b3559963f0ad40a7bfa6c23b0098275c0b5ebe"
SRC_URI = "git://gitlab.freedesktop.org/pipewire/wireplumber.git;protocol=https \
	   file://wireplumber_meson.patch \	 
	  "

S = "${WORKDIR}/git"

DEPENDS = "pipewire glib-2.0 glib-2.0-native lua"

#inherit meson pkgconfig python3native
inherit ${@bb.utils.contains('DISTRO_FEATURES', 'dunfell', 'meson pkgconfig python3native', '', d)}


FILES_${PN} += "/usr/*"
