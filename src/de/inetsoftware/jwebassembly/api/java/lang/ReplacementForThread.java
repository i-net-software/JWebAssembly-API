/*
 * Copyright 2020 - 2026 Volker Berlin (i-net software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.inetsoftware.jwebassembly.api.java.lang;

import de.inetsoftware.jwebassembly.api.annotation.Replace;
import de.inetsoftware.jwebassembly.api.annotation.WasmTextCode;

/**
 * Replacement methods for the class java.lang.Thread.
 *
 * @author Volker Berlin
 */
class ReplacementForThread {

    private static Thread current;

    private static Object[] scopedValueCache;

    /**
     * Replacement for registerNatives().
     */
    @Replace( "java/lang/Thread.registerNatives()V" )
    static void registerNatives() {
    }

    /**
     * Replacement for currentThread().
     */
    @Replace( value = "java/lang/Thread.currentThread()Ljava/lang/Thread;", maxVersion = 18 )
    static Thread currentThread() {
        if( current == null ) {
            createCurrentThread( "main" );
        }
        return current;
    }

    /**
     * Replacement for currentThread() in Java 19 and higher.
     */
    @Replace( value = "java/lang/Thread.currentThread()Ljava/lang/Thread;", minVersion = 19 )
    static Thread currentThread19() {
        if( current == null ) {
            createCurrentThread19( "main" );
        }
        return current;
    }

    /**
     * Create the main thread instance. The code is like:
     * <code> 
     * current = new Thread( new threadGroup(), name );
     * </code>
     * but it set the current value before the constructor is invoked
     * @param name the string of the thread name
     */
    @WasmTextCode( "struct.new_default java/lang/ThreadGroup " // create object ThreadGroup
                    + "local.tee 1 " // ThreadGroup
                    + "call $java/lang/ThreadGroup.<init>()V " // invoke default, private constructor
                    + "struct.new_default java/lang/Thread " // create object Thread
                    + "local.tee 2 " // Thread
                    + "global.set $de/inetsoftware/jwebassembly/api/java/lang/ReplacementForThread.current " // set the currentThread before calling the constructor
                    + "local.get 2 " // Thread
                    + "i32.const 5 " //
                    + "struct.set java/lang/Thread priority " // set priority to 5
                    + "local.get 2 " // Thread
                    + "local.get 1 " // ThreadGroup
                    + "local.get 0 " // name
                    + "call $java/lang/Thread.<init>(Ljava/lang/ThreadGroup;Ljava/lang/String;)V " // invoke Thread constructor
    )
    private static native void createCurrentThread( String name );

    /**
     * Variant of createCurrentThread() for Java 19 and higher. The field priority was moved to Thread$FieldHolder which
     * is created in the constructor. If the current thread creates itself then the priority of the parent is not used.
     * @param name the string of the thread name
     */
    @WasmTextCode( "struct.new_default java/lang/ThreadGroup " // create object ThreadGroup
                    + "local.tee 1 " // ThreadGroup
                    + "call $java/lang/ThreadGroup.<init>()V " // invoke default, private constructor
                    + "struct.new_default java/lang/Thread " // create object Thread
                    + "local.tee 2 " // Thread
                    + "global.set $de/inetsoftware/jwebassembly/api/java/lang/ReplacementForThread.current " // set the currentThread before calling the constructor
                    + "local.get 2 " // Thread
                    + "local.get 1 " // ThreadGroup
                    + "local.get 0 " // name
                    + "call $java/lang/Thread.<init>(Ljava/lang/ThreadGroup;Ljava/lang/String;)V " // invoke Thread constructor
    )
    private static native void createCurrentThread19( String name );

    /**
     * Replacement for currentCarrierThread() in Java 19 and higher. There are no virtual threads.
     *
     * @return the current thread
     */
    @Replace( "java/lang/Thread.currentCarrierThread()Ljava/lang/Thread;" )
    static Thread currentCarrierThread() {
        return Thread.currentThread();
    }

    /**
     * Replacement for the static code of the constants of the virtual threads in Java 19 and higher. The original pulls the
     * permissions, the security policy and many more into the module.
     */
    @Replace( "java/lang/Thread$Constants.<clinit>()V" )
    private static void initConstants() {
        // nothing
    }

    /**
     * Replacement for the native method ensureMaterializedForStackWalk() in Java 21.
     *
     * @param o
     *            the bindings of the scoped values
     */
    @Replace( "java/lang/Thread.ensureMaterializedForStackWalk(Ljava/lang/Object;)V" )
    static void ensureMaterializedForStackWalk( Object o ) {
        // nothing
    }

    /**
     * Replacement for the native method findScopedValueBindings() in Java 25. The original search the bindings on the stack
     * if the bindings of the thread are lost.
     *
     * @return always null, there are no bindings on the stack
     */
    @Replace( "java/lang/Thread.findScopedValueBindings()Ljava/lang/Object;" )
    static Object findScopedValueBindings() {
        return null;
    }

    /**
     * Replacement for the native method scopedValueCache() in Java 25.
     *
     * @return the cache of the current thread or null
     */
    @Replace( "java/lang/Thread.scopedValueCache()[Ljava/lang/Object;" )
    static Object[] scopedValueCache() {
        return scopedValueCache;
    }

    /**
     * Replacement for the native method setScopedValueCache() in Java 25.
     *
     * @param cache
     *            the new cache of the current thread
     */
    @Replace( "java/lang/Thread.setScopedValueCache([Ljava/lang/Object;)V" )
    static void setScopedValueCache( Object[] cache ) {
        scopedValueCache = cache;
    }

    /**
     * Replacement for isVirtual() in Java 19 and higher.
     *
     * @return always false
     */
    @Replace( "java/lang/Thread.isVirtual()Z" )
    public final boolean isVirtual() {
        return false;
    }

    /**
     * Replacement for isCCLOverridden(Class). The original is only needed for the permission check of a
     * SecurityManager. But it is called in the constructor of every thread, also of the current thread, and it pulls
     * a ConcurrentHashMap, ThreadLocalRandom, reflection and permissions into the module. There is never a
     * SecurityManager in WebAssembly.
     *
     * @param cl
     *            the class of the thread
     * @return always false
     */
    @Replace( "java/lang/Thread.isCCLOverridden(Ljava/lang/Class;)Z" )
    private static boolean isCCLOverridden( Class<?> cl ) {
        return false;
    }

    /**
     * Replacement for yield().
     */
    @Replace( "java/lang/Thread.yield()V" )
    static void yield() {
        // nothing
    }

    /**
     * Replacement for getContextClassLoader().
     */
    @Replace( "java/lang/Thread.getContextClassLoader()Ljava/lang/ClassLoader;" )
    public ClassLoader getContextClassLoader() {
        return null;
    }

    /**
     * Replacement for holdsLock().
     */
    @Replace( "java/lang/Thread.holdsLock(Ljava/lang/Object;)Z" )
    public static boolean holdsLock(Object obj) {
        return true;
    }

    /**
     * Replacement for setPriority0().
     */
    @Replace( "java/lang/Thread.setPriority0(I)V" )
    static void setPriority0( Thread THIS, int newPriority ) {
        // nothing
    }

    /**
     * Replacement for setNativeName() in Java 9 and higher.
     */
    @Replace( "java/lang/Thread.setNativeName(Ljava/lang/String;)V" )
    static void setNativeName( Thread THIS, String name ) {
        // nothing
    }

    /**
     * Replacement for interrupt0().
     */
    @Replace( "java/lang/Thread.interrupt0()V" )
    static void interrupt0( Thread THIS ) {
        // nothing
    }

    /**
     * Replacement for clearInterruptEvent() in Java 14 and higher.
     */
    @Replace( "java/lang/Thread.clearInterruptEvent()V" )
    static void clearInterruptEvent() {
        // nothing
    }

    /**
     * Replacement for interrupt0().
     */
    @Replace( "java/lang/Thread.isInterrupted(Z)Z" )
    boolean isInterrupted(boolean ClearInterrupted) {
        return false;
    }

    /**
     * Replacement for interrupt0().
     */
    @Replace( "java/lang/Thread.start()V" )
    static void start( Thread THIS ) {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for start(ThreadContainer) in Java 19 and higher.
     */
    @Replace( "java/lang/Thread.start(Ljdk/internal/vm/ThreadContainer;)V" )
    static void start( Thread THIS, Object container ) {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for isAlive().
     */
    @Replace( "java/lang/Thread.isAlive()Z" )
    boolean isAlive() {
        return false;
    }
}
