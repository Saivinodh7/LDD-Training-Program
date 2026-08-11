# Character Driver

Typical development sequence:

```text
module_init
    |
    v
device number
    |
    v
cdev
    |
    v
class/device
    |
    v
/dev/<device>
    |
    v
open/read/write/ioctl
    |
    v
module_exit
```

Useful target commands:

```bash
ls -l /dev
cat /proc/devices
dmesg
```

Add the customized character-driver source and test application here.
