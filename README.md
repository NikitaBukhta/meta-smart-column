# meta-smart-column

Yocto layer for [SmartColumn](https://github.com/NikitaBukhta/SmartColumn), a
smart speaker. It defines the image, the target machines and the recipes of
the application stack.

You don't normally clone it by hand: the SmartColumn build scripts fetch it at
the commit pinned in `build-config/smartcolumn-wrynose.conf.json`. See the
[SmartColumn README](https://github.com/NikitaBukhta/SmartColumn#readme) to
build and run the image.

The application source (`smart-column-platform`) is private, so the image
builds only with access to it. Otherwise use the prebuilt release artifacts.

## Contents

| Path | What it is |
|------|------------|
| `recipes-core/images/smart-column-image.bb` | The image: `core-image-minimal` plus the SmartColumn stack; the SDK ships `whisper-lib-dev` and `spdlog-dev` |
| `recipes-core/packagegroups/packagegroup-smart-column.bb` | Packages that make up the stack, the pipewire sound server among them |
| `recipes-core/smart-column-platform/` | Main application: the `sm-*` daemons, started by systemd |
| `recipes-support/whisper-lib/` | [whisper.cpp](https://github.com/ggml-org/whisper.cpp) speech recognition library |
| `recipes-multimedia/pipewire/` | pipewire without camera support; points system services to the system-wide pipewire |
| `recipes-multimedia/wireplumber/` | Enables the system-wide wireplumber session manager |
| `recipes-devtools/qemu/` | Lets the build's QEMU find pipewire's plugins, for its sound card; a host tool, not in the image |
| `conf/fragments/rpi4-64.conf` | Fragment selecting the Raspberry Pi 4 (64-bit), with its 3.5 mm audio jack on |
| `conf/fragments/audio.conf` | Fragment adding each machine's sound drivers; SmartColumn enables it for every machine |
| `conf/machine/qemu-rpi4-64.conf` | QEMU arm64 tuned for the Raspberry Pi 4 CPU, so both share packages and sstate; its sound card plays through the host's pipewire |
| `conf/machine/qemu-x86-64.conf` | qemux86-64 under its own name (oe-core's file of the same name would shadow it), with 2 GB of RAM and a sound card through the host's pipewire |

## Audio

pipewire and wireplumber run system-wide as the `pipewire` user, with the
socket in `/run/pipewire`. The `sm-*` daemons find it through
`PIPEWIRE_RUNTIME_DIR`, which systemd gives every service. A login shell
doesn't get it, so export it before using the tools by hand:

```bash
export PIPEWIRE_RUNTIME_DIR=/run/pipewire
wpctl status
```

## Dependencies

Yocto release `wrynose`:

- [openembedded-core](https://git.openembedded.org/openembedded-core)
- [meta-openembedded](https://git.openembedded.org/meta-openembedded):
  `meta-oe` (spdlog), `meta-multimedia` (pipewire, wireplumber) and
  `meta-python`, which `meta-multimedia` needs
- [meta-raspberrypi](https://git.yoctoproject.org/meta-raspberrypi) — for the Raspberry Pi 4 only

## Update recipe revisions

Moves every `*_git.bb` recipe to the tag matching its `PV`, or to its branch
head when there is no such tag. Run it from a shell with the build
environment sourced:

```bash
./utils/scripts/update_recipes.sh
```

## License

[MIT](COPYING.MIT). Provided "as is", without warranty of any kind.

Covers the layer's metadata only. Fetched sources keep their own licenses;
`smart-column-platform` is proprietary.
