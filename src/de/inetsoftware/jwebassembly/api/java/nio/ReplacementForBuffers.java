/*
 * Copyright 2026 Volker Berlin (i-net software)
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
package de.inetsoftware.jwebassembly.api.java.nio;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for the method putBuffer() of the buffers in java.nio. It exists since Java 16 and is used from
 * put(XBuffer). The original copies the memory with Unsafe.copyMemory() also for buffers with an array. This is not
 * possible in WebAssembly.
 *
 * @author Volker Berlin
 */
class ReplacementForBuffers {

    @Replace( "java/nio/ByteBuffer.putBuffer(ILjava/nio/ByteBuffer;II)V" )
    static void putBuffer( ByteBuffer THIS, int pos, ByteBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/CharBuffer.putBuffer(ILjava/nio/CharBuffer;II)V" )
    static void putBuffer( CharBuffer THIS, int pos, CharBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/ShortBuffer.putBuffer(ILjava/nio/ShortBuffer;II)V" )
    static void putBuffer( ShortBuffer THIS, int pos, ShortBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/IntBuffer.putBuffer(ILjava/nio/IntBuffer;II)V" )
    static void putBuffer( IntBuffer THIS, int pos, IntBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/LongBuffer.putBuffer(ILjava/nio/LongBuffer;II)V" )
    static void putBuffer( LongBuffer THIS, int pos, LongBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/FloatBuffer.putBuffer(ILjava/nio/FloatBuffer;II)V" )
    static void putBuffer( FloatBuffer THIS, int pos, FloatBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }

    @Replace( "java/nio/DoubleBuffer.putBuffer(ILjava/nio/DoubleBuffer;II)V" )
    static void putBuffer( DoubleBuffer THIS, int pos, DoubleBuffer src, int srcPos, int n ) {
        if( pos <= srcPos ) {
            for( int i = 0; i < n; i++ ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        } else {
            // the buffers can share the same array
            for( int i = n - 1; i >= 0; i-- ) {
                THIS.put( pos + i, src.get( srcPos + i ) );
            }
        }
    }
}
