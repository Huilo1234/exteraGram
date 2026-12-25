# Startup benchmarking

The `baselineprofile` Android test module contains two Macrobenchmark tests in
`StartupMacrobenchmarks.kt`:

- `coldStartup`: force-stop launch path, measuring startup timing and frame timing.
- `warmStartup`: warm-process launch path, measuring the same metrics.

Both tests resolve the application ID from the `targetAppId` instrumentation argument already supplied by
the `baselineprofile` Gradle module. They do not need a hard-coded package name.

## Run

Use a physical Android device with USB debugging enabled. The baselineprofile module is configured to
use connected devices. In Android Studio, run `StartupMacrobenchmarks` from the
`baselineprofile` module, selecting a supported app/test variant.

To discover the exact connected-test task for the selected ABI/flavor in your installed Gradle and
Android Gradle Plugin versions:

```bash
./gradlew :baselineprofile:tasks --all
```

Select the generated `connected...AndroidTest` task for the corresponding `lite` or `full`
and ABI variant. The module limits variants and build types in `baselineprofile/build.gradle`.

## Keep comparisons valid

1. Use the same physical device, Android build, app flavor, ABI, account state and local data.
2. Use the same signing/configuration and do not compare a debug build with a release build.
3. Reboot or cool the device before a run; avoid charging, thermal throttling and background activity.
4. Run each test more than once. Keep the raw Android Benchmark output and compare medians and
   distribution, not the best single iteration.
5. Record the tested app commit SHA and the benchmark test commit SHA with each result.
6. Treat cold and warm startup as separate metrics. Do not mix first-install, first-login or
   post-update work with routine startup.

## What to record

- `timeToInitialDisplayMs` and `timeToFullDisplayMs` from `StartupTimingMetric`.
- Frame timing / jank metrics from `FrameTimingMetric`.
- Device model, Android version/build, ABI, app variant, compilation mode and commit SHA.
- Any ANRs, crashes or startup behavior changes.

A performance change is accepted only when the improvement is repeatable and does not regress the
other tested paths. This benchmark setup has been added but has not yet been executed on a device;
there are no measured performance claims yet.
