DESTINATION = "libiec61850 Example"
LICENSE = "GPL-3"
LIC_FILES_CHKSUM = "file://COPYING;md5=d32239bcb673463ab874e80d47fae504"
SRC_URI = "git://github.com/mz-automation/libiec61850.git;protocol=https;branch=v1.6_develop"
SRCREV = "4f490f174b837bad4673af1f0fb48d0c0fced9ea"

S="${WORKDIR}/git"
do_compile(){
    cd ${S}
    make
}
do_install(){
    make DESTDIR=${D} install
}
