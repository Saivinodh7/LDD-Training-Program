# U-Boot Board Initialization

Board initialization happens before the Linux kernel is started.

## Typical sequence

```text
Reset
 |
 v
U-Boot low-level initialization
 |
 v
Clock / DRAM / GPIO / board configuration
 |
 v
U-Boot command shell
 |
 v
bootcmd
 |
 v
Linux
```

## Training notes

The observed board identifies as:

```text
CPU:   i.MX6ULL rev1.1
DRAM:  256 MiB
NAND:  256 MiB
Board: VIYARA MX6ULL IOT Board
```

Place customized board-init source changes and explanations here.

## When modifying board init

Document:

1. Original file
2. Original behavior
3. Change made
4. Register/pin affected
5. Why the change is required
6. How it was tested
