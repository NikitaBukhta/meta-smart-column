# Debug setup shared by the QEMU machines of this layer. Boards don't include it,
# so their images stay release ones.

# The application with -Og -g. Only this recipe: the libraries keep their
# optimization and the sstate shared with the boards.
DEBUG_BUILD:pn-smart-column-platform = "1"

# Keep symbols in the binary, so a remote GDB gets them from the target.
INHIBIT_PACKAGE_STRIP:pn-smart-column-platform = "1"

# gdb, gdbserver and strace in the guest;
# ssh/sftp into it: ssh -p 2222 root@localhost
EXTRA_IMAGE_FEATURES += "tools-debug ssh-server-openssh"

# Debug symbols of the whole image, next to it: <image>.rootfs-dbg.tar.bz2
IMAGE_GEN_DEBUGFS = "1"
IMAGE_FSTYPES_DEBUGFS = "tar.bz2"

# slirp NAT: the guest is reachable only through ports forwarded to the host's
# localhost. runqemu's defaults (22, 23) plus gdbserver of sm-keyword-catcherd.
QB_SLIRP_OPT = "-netdev user,id=net0,hostfwd=tcp:127.0.0.1:2222-:22,hostfwd=tcp:127.0.0.1:2323-:23,hostfwd=tcp:127.0.0.1:2345-:2345"
