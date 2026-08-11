# I2C Pin Mux

I2C needs:

- SDA pad mux
- SCL pad mux
- Correct I2C controller
- Correct electrical configuration
- Pull-ups on the physical bus

Linux checks:

```bash
i2cdetect -l
i2cdetect -y <bus>
```

Only run bus scans on a bus where you know the devices and electrical setup.
