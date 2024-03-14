SRC_URI += "file://udhcpc@.service"


do_install_append() {
    # removing dependency of network@.service on MOCA_INTERACE as raspberry pi does not have MOCA.
    sed -i -e '/device.properties/s/^/#/' ${D}/lib/systemd/system/network@.service
    sed -i -e '/MOCA_INTERFACE/s/^/#/' ${D}/lib/systemd/system/network@.service

    sed -i '/EnvironmentFile=\/etc\/device.properties/a ExecStartPre=/bin/sh -c '\''if [ "$BUILD_TYPE" == "prod" ] && [ -f /proc/sys/kernel/sysrq ]; then sysctl -w "kernel.sysrq=0"; fi'\''' ${D}/lib/systemd/system/network@.service

    sed -i '/ExecStart=\/sbin\/ip link set dev %i up/a ExecStartPost=-\/lib\/rdk\/disableUnusedInterfaces.sh %i' ${D}/lib/systemd/system/network@.service

    sed -i 's/\(ExecReload=\/sbin\/ip addr flush dev %i\) scope global/\1/g; s/\(ExecStop=-\/sbin\/ip addr flush dev %i\) scope global/\1/g' ${D}/lib/systemd/system/network@.service
 
    sed -i '/ExecStop=-\/sbin\/ip addr flush dev %i/a ExecStop=-\/sbin\/ip link set dev %i down' ${D}/lib/systemd/system/network@.service

    sed -i '$d' ${D}/lib/systemd/system/network@.service

    install -d ${D}${sysconfdir}/systemd/system/multi-user.target.wants
    ln -sf ${systemd_unitdir}/system/udhcpc@.service ${D}${sysconfdir}/systemd/system/multi-user.target.wants/udhcpc@eth0.service
    ln -sf ${systemd_unitdir}/system/udhcpc@.service ${D}${sysconfdir}/systemd/system/multi-user.target.wants/udhcpc@wlan0.service
}
FILES_${PN} += "/etc/systemd \
                /etc/systemd/system \
                /etc/systemd/system/multi-user.target.wants \
                /etc/systemd/system/multi-user.target.wants/udhcpc@eth0.service \
                /etc/systemd/system/multi-user.target.wants/udhcpc@wlan0.service"

