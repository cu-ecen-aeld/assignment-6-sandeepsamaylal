SUMMARY = "Build and install ldd3 misc-modules"
DESCRIPTION = "Builds hello and faulty kernel modules from assignment-7 ldd3"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignment-7-sandeepsamaylal.git;protocol=ssh;branch=main \
           file://0001-Makefile-build-only-misc-modules-and-scull.patch \
           file://0002-misc-modules-build-only-hello-faulty-and-fix-include.patch \
           file://misc-modules-start-stop \
          "

PV = "1.0+git${SRCPV}"
SRCREV = "35eebf00a6e7e815e3830a0120d59491d4b581ce"

S = "${WORKDIR}/git"

inherit module update-rc.d

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "misc-modules-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 55 25"

RDEPENDS:${PN} += "kernel-module-hello kernel-module-faulty-aesd"
FILES:${PN} += "${sysconfdir}/init.d/misc-modules-start-stop"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"

do_configure[noexec] = "1"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${WORKDIR}/misc-modules-start-stop ${D}${sysconfdir}/init.d/misc-modules-start-stop
}
