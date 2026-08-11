# SD Card Boot

## Prepare

Identify the SD device carefully on the host:

```bash
lsblk
sudo fdisk -l
```

Do not substitute the wrong `/dev/sdX`.

Typical artifacts:

```text
zImage
<board>.dtb
rootfs
U-Boot image
```

## U-Boot-side verification

```text
mmc list
mmc dev 0
mmc info
```

List files on a FAT partition:

```text
fatls mmc 0:1
```

Load a kernel:

```text
fatload mmc 0:1 ${loadaddr} zImage
```

Load DTB:

```text
fatload mmc 0:1 ${fdt_addr} <board>.dtb
```

Check:

```text
echo ${filesize}
printenv loadaddr
printenv fdt_addr
```

Boot:

```text
bootz ${loadaddr} - ${fdt_addr}
```

The exact partition number, filenames, and addresses depend on the board
environment.
