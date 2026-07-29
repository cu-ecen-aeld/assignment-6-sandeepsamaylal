LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignment-7-sandeepsamaylal.git;protocol=ssh;branch=main \
		   file://0001-Makefile-build-only-misc-modules-and-scull.patch \
		   file://0002-scull-fix-include-path-for-kbuild.patch \
		   file://scull-start-stop \
		  "

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "35eebf00a6e7e815e3830a0120d59491d4b581ce"

S = "${WORKDIR}/git"

inherit module update-rc.d

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "scull-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 60 20"

RDEPENDS:${PN} += "kernel-module-scull"
FILES:${PN} += "${sysconfdir}/init.d/scull-start-stop"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/scull"

do_configure[noexec] = "1"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${WORKDIR}/scull-start-stop ${D}${sysconfdir}/init.d/scull-start-stop
}
