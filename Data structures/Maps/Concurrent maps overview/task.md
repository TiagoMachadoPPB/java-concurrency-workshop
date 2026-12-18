# `ConcurrentHashMap`

Normal `HashMap` is not thread safe.
All operations can make map inconsistent.
Individual operations on `ConcurrentHashMap` are thread safe.
However, a *sequence* of such operations is not atomic - another thread can change the map in between.
For example, this is broken.
Can you tell why?

```java
ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();
if(!map.containsKey("key")) {
    map.put("key", 1);
} else {
    map.put("key", map.get("key") + 1);
}
```

<div class="hint">

Two threads can both see `containsKey("key") == false` and both `put("key", 1)` - or both `get()` the same value and both write back `value + 1`. Either way one update is lost: each call is thread-safe, but the gap between the calls isn't (a *check-then-act* race).
The fix is to perform the whole read-modify-write as a single atomic operation of the map - that's your next task.

</div>

# More materials

* [Why accessing Java HashMap may cause infinite loop in concurrent environment](https://www.pixelstech.net/article/1585457836-Why-Java-HashMap-is-considered-as-thread-unsafe)
* [Java HashMap.get(Object) infinite loop](https://stackoverflow.com/questions/35534906/java-hashmap-getobject-infinite-loop)
* [`ConcurrentHashMap` Javadoc](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html)
