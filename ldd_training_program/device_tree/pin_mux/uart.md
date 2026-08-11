# UART Pin Mux

UART configuration normally requires:

1. Correct UART controller node
2. Correct pinctrl group
3. Correct pad alternate function
4. Correct baud/console configuration

Check the live serial console:

```bash
dmesg | grep -i tty
cat /proc/cmdline
```

The training board used:

```text
console=ttymxc0,115200
```

Do not assume `ttymxc0` is the same UART on another board/BSP.
