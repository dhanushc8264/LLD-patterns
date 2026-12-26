# Logger package notes

This package demonstrates several ways to implement a Singleton: one shared logger instance is returned instead of allowing callers to construct their own. Each class exposes the same `info`, `warn`, and `error` methods, which currently print to standard output.

## Implementations at a glance

| Implementation | Creation | Thread-safe? | Main trade-off |
| --- | --- | --- | --- |
| `BasicSingleton` | Lazy | No | Simple, but concurrent first calls can create different instances. |
| `ThreadsafeSingleton` | Lazy | Yes | Simple synchronization, but every call to `createInstance()` takes the class lock. |
| `DoubleCheckedLockingSingleton` | Intended to be lazy | **No, as currently written** | The current code is missing the second null check and `volatile`; see below. |
| `EagerSingleton` | When the class is initialized | Yes | Simple and fast to access, but created even if nobody uses it. |
| `EnumLogger` | Enum initialization | Yes | The usual robust, concise Singleton choice in Java. |

## Details and when to use each

### `BasicSingleton`

`createInstance()` creates the object only when it is first requested. The private constructor prevents callers from using `new BasicSingleton()` directly.

- **Use it to learn or demonstrate lazy initialization** when only one thread will access it.
- **Do not use it when multiple threads may call it concurrently.** The null check and assignment are not synchronized, so two callers can both create an instance.

### `ThreadsafeSingleton`

The whole static `createInstance()` method is synchronized. This makes initialization safe when multiple threads call it, and only one instance is assigned.

- **Use it for a straightforward lazy, thread-safe implementation** when the synchronization cost is acceptable.
- The class lock is acquired on every call, even after the instance exists. For this small example the cost is usually immaterial; it can matter in a frequently called accessor.

### `DoubleCheckedLockingSingleton`

The comments describe the intended optimization: check before locking, then synchronize only while creating the instance. However, the current method does not check `instance` again inside the synchronized block, and `instance` is not declared `volatile`. As written, it is **not a correct double-checked-locking implementation**: concurrent callers can each assign a new object in turn, and the unsynchronized read does not have the visibility guarantees required by this pattern.

- **Use double-checked locking only when lazy creation is needed and avoiding a lock on every access is worthwhile.** In Java, a correct version needs a `volatile` instance field and a second null check inside the synchronized block.
- If this variant is intended to be used rather than studied, fix those two issues first. Otherwise, `ThreadsafeSingleton` is the simpler safe lazy option here.

### `EagerSingleton`

The static instance is created as part of class initialization. Java safely coordinates class initialization, so callers can access the initialized instance without synchronizing `createInstance()`.

- **Use it when the logger is inexpensive to create and will be needed.** It avoids lazy-initialization checks when retrieving the instance.
- The object is created even if the application never calls `createInstance()`. Class initialization is deferred until the class is actively used, rather than necessarily happening at application startup.

### `EnumLogger`

`INSTANCE` is the enum's sole constant, so callers use `EnumLogger.INSTANCE` directly instead of calling a factory method. Java handles enum initialization safely; enum singletons also avoid the usual serialization and reflective-construction pitfalls of ordinary singleton classes.

- **Prefer this for a simple Java Singleton** unless lazy construction or some other special requirement rules it out.
- This is the form currently used by `OrderService`.

## Choosing a variant

- **For a typical Java Singleton:** choose `EnumLogger`.
- **For lazy construction with minimal complexity:** choose `ThreadsafeSingleton` when access can be synchronized, or use a properly implemented initialization-on-demand holder if you want lazy access without locking each call.
- **For eager construction:** choose `EagerSingleton` when creation is cheap and the instance is expected to be used.
- **For a concurrency lesson:** compare `BasicSingleton` with `ThreadsafeSingleton`; keep `BasicSingleton` out of multi-threaded use.
- **For double-checked locking:** treat the current `DoubleCheckedLockingSingleton` as an example to correct, not as a safe implementation.

## Where the examples are used

`OrderService` stores `EnumLogger.INSTANCE`; `PaymentService` stores the result of `BasicSingleton.createInstance()`. These show the two access styles, but the latter inherits `BasicSingleton`'s lack of thread safety. The imports in those service files that are not used have no effect on which logger implementation runs.

## Scope of this demo

These classes demonstrate Singleton creation, not a production logging system. They print directly to standard output and have no configurable levels, appenders, formatting, or structured logging. Also, a Singleton guarantees one instance per class loader—not necessarily one instance across an entire multi-class-loader process.