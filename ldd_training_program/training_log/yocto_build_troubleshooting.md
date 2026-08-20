# Task 07 - Yocto / i.MX6ULL Troubleshooting

## Layer compatibility

Check:

```bash
bitbake-layers show-layers
```

A layer may support a different Yocto release than the active core layer.
Use matching branches/releases.

## Machine name

Do not assume the machine name from the board marketing name.

The training environment used:

```text
MACHINE = "myd-y6ull14x14"
```

Verify the machine exists:

```bash
find meta-* -name '*.conf' | grep -i y6ull
```

## BitBake as root

Do not run normal BitBake builds as root. Use the intended non-root build
account.

## Locale

If the build reports locale problems, verify:

```bash
locale
locale -a
```

and configure a UTF-8 locale appropriate for the host/container.

## Old Yocto / host Python issues

Older Yocto releases can require older host dependencies. When using an old
BSP, a matching container/host environment is often safer than modifying a
modern host globally.

## Firmware warnings

A message such as:

```text
imx-sdma firmware not found
```

means the runtime/kernel firmware configuration needs investigation. Do not
assume it is harmless if the affected peripheral is required.

## Root filesystem panic

Example:

```text
VFS: Unable to mount root fs on unknown-block(179,2)
```

Check:

```bash
cat /proc/cmdline
```

and verify:

- kernel has the required MMC/filesystem support
- rootfs is actually on the selected partition
- U-Boot `mmcdev/mmcpart/mmcroot` values match the storage layout
- DTB matches the hardware
- partition numbering is correct

## WIC image

Typical output can look like:

```text
core-image-minimal-<machine>.rootfs-<timestamp>.wic.zst
```

Before flashing, identify the exact generated file:

```bash
ls -lh tmp/deploy/images/<machine>/*.wic*
```

Always verify the removable-device name with `lsblk` before writing an image.
