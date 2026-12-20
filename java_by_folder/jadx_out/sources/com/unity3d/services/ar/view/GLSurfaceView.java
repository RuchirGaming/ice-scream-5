package com.unity3d.services.ar.view;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class GLSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    private static final boolean LOG_ATTACH_DETACH = false;
    private static final boolean LOG_EGL = false;
    private static final boolean LOG_PAUSE_RESUME = false;
    private static final boolean LOG_RENDERER = false;
    private static final boolean LOG_RENDERER_DRAW_FRAME = false;
    private static final boolean LOG_SURFACE = false;
    private static final boolean LOG_THREADS = false;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    private static final String TAG = "GLSurfaceView";
    private static final GLThreadManager sGLThreadManager = new GLThreadManager();
    private int mDebugFlags;
    private boolean mDetached;
    private EGLConfigChooser mEGLConfigChooser;
    private int mEGLContextClientVersion;
    private EGLContextFactory mEGLContextFactory;
    private EGLWindowSurfaceFactory mEGLWindowSurfaceFactory;
    private GLThread mGLThread;
    private GLWrapper mGLWrapper;
    private boolean mPreserveEGLContextOnPause;
    private Renderer mRenderer;
    private final WeakReference<GLSurfaceView> mThisWeakRef;

    public interface EGLConfigChooser {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    public interface EGLContextFactory {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    public interface EGLWindowSurfaceFactory {
        EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    public interface GLWrapper {
        GL wrap(GL gl);
    }

    public interface Renderer {
        void onDrawFrame(GL10 gl10);

        void onSurfaceChanged(GL10 gl10, int i, int i2);

        void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig);
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    public GLSurfaceView(Context context) {
        super(context);
        this.mThisWeakRef = new WeakReference<>(this);
        init();
    }

    public GLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mThisWeakRef = new WeakReference<>(this);
        init();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.mGLThread != null) {
                this.mGLThread.requestExitAndWait();
            }
        } finally {
            super.finalize();
        }
    }

    private void init() {
        getHolder().addCallback(this);
    }

    public void setGLWrapper(GLWrapper gLWrapper) {
        this.mGLWrapper = gLWrapper;
    }

    public void setDebugFlags(int i) {
        this.mDebugFlags = i;
    }

    public int getDebugFlags() {
        return this.mDebugFlags;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.mPreserveEGLContextOnPause = z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.mPreserveEGLContextOnPause;
    }

    public void setRenderer(Renderer renderer) {
        checkRenderThreadState();
        if (this.mEGLConfigChooser == null) {
            this.mEGLConfigChooser = new SimpleEGLConfigChooser(true);
        }
        if (this.mEGLContextFactory == null) {
            this.mEGLContextFactory = new DefaultContextFactory();
        }
        if (this.mEGLWindowSurfaceFactory == null) {
            this.mEGLWindowSurfaceFactory = new DefaultWindowSurfaceFactory();
        }
        this.mRenderer = renderer;
        GLThread gLThread = new GLThread(this.mThisWeakRef);
        this.mGLThread = gLThread;
        gLThread.start();
    }

    public void setEGLContextFactory(EGLContextFactory eGLContextFactory) {
        checkRenderThreadState();
        this.mEGLContextFactory = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        checkRenderThreadState();
        this.mEGLWindowSurfaceFactory = eGLWindowSurfaceFactory;
    }

    public void setEGLConfigChooser(EGLConfigChooser eGLConfigChooser) {
        checkRenderThreadState();
        this.mEGLConfigChooser = eGLConfigChooser;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new SimpleEGLConfigChooser(z));
    }

    public void setEGLConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
        setEGLConfigChooser(new ComponentSizeChooser(i, i2, i3, i4, i5, i6));
    }

    public void setEGLContextClientVersion(int i) {
        checkRenderThreadState();
        this.mEGLContextClientVersion = i;
    }

    public void setRenderMode(int i) {
        this.mGLThread.setRenderMode(i);
    }

    public int getRenderMode() {
        return this.mGLThread.getRenderMode();
    }

    public void requestRender() {
        this.mGLThread.requestRender();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mGLThread.surfaceCreated();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mGLThread.surfaceDestroyed();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.mGLThread.onWindowResize(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.requestRenderAndNotify(runnable);
        }
    }

    public void onPause() {
        this.mGLThread.onPause();
    }

    public void onResume() {
        this.mGLThread.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.mGLThread.queueEvent(runnable);
    }

    public void swapBuffers() {
        this.mGLThread.swapBuffers();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mDetached && this.mRenderer != null) {
            GLThread gLThread = this.mGLThread;
            int renderMode = gLThread != null ? gLThread.getRenderMode() : 1;
            GLThread gLThread2 = new GLThread(this.mThisWeakRef);
            this.mGLThread = gLThread2;
            if (renderMode != 1) {
                gLThread2.setRenderMode(renderMode);
            }
            this.mGLThread.start();
        }
        this.mDetached = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.requestExitAndWait();
        }
        this.mDetached = true;
        super.onDetachedFromWindow();
    }

    private class DefaultContextFactory implements EGLContextFactory {
        private int EGL_CONTEXT_CLIENT_VERSION;

        private DefaultContextFactory() {
            this.EGL_CONTEXT_CLIENT_VERSION = 12440;
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.EGL_CONTEXT_CLIENT_VERSION, GLSurfaceView.this.mEGLContextClientVersion, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLSurfaceView.this.mEGLContextClientVersion == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            EglHelper.throwEglException("eglDestroyContex", egl10.eglGetError());
        }
    }

    private static class DefaultWindowSurfaceFactory implements EGLWindowSurfaceFactory {
        private DefaultWindowSurfaceFactory() {
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e(GLSurfaceView.TAG, "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    private abstract class BaseConfigChooser implements EGLConfigChooser {
        protected int[] mConfigSpec;

        abstract EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public BaseConfigChooser(int[] iArr) {
            this.mConfigSpec = filterConfigSpec(iArr);
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.mConfigSpec, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i = iArr[0];
            if (i <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            if (!egl10.eglChooseConfig(eGLDisplay, this.mConfigSpec, eGLConfigArr, i, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigChooseConfig = chooseConfig(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigChooseConfig != null) {
                return eGLConfigChooseConfig;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        private int[] filterConfigSpec(int[] iArr) {
            if (GLSurfaceView.this.mEGLContextClientVersion != 2 && GLSurfaceView.this.mEGLContextClientVersion != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (GLSurfaceView.this.mEGLContextClientVersion == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }
    }

    private class ComponentSizeChooser extends BaseConfigChooser {
        protected int mAlphaSize;
        protected int mBlueSize;
        protected int mDepthSize;
        protected int mGreenSize;
        protected int mRedSize;
        protected int mStencilSize;
        private int[] mValue;

        public ComponentSizeChooser(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.mValue = new int[1];
            this.mRedSize = i;
            this.mGreenSize = i2;
            this.mBlueSize = i3;
            this.mAlphaSize = i4;
            this.mDepthSize = i5;
            this.mStencilSize = i6;
        }

        @Override // com.unity3d.services.ar.view.GLSurfaceView.BaseConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iFindConfigAttrib = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int iFindConfigAttrib2 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (iFindConfigAttrib >= this.mDepthSize && iFindConfigAttrib2 >= this.mStencilSize) {
                    int iFindConfigAttrib3 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int iFindConfigAttrib4 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int iFindConfigAttrib5 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int iFindConfigAttrib6 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (iFindConfigAttrib3 == this.mRedSize && iFindConfigAttrib4 == this.mGreenSize && iFindConfigAttrib5 == this.mBlueSize && iFindConfigAttrib6 == this.mAlphaSize) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.mValue) ? this.mValue[0] : i2;
        }
    }

    private class SimpleEGLConfigChooser extends ComponentSizeChooser {
        public SimpleEGLConfigChooser(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    private static class EglHelper {
        EGL10 mEgl;
        EGLConfig mEglConfig;
        EGLContext mEglContext;
        EGLDisplay mEglDisplay;
        EGLSurface mEglSurface;
        private WeakReference<GLSurfaceView> mGLSurfaceViewWeakRef;

        public static String formatEglError(String str, int i) {
            return "";
        }

        public EglHelper(WeakReference<GLSurfaceView> weakReference) {
            this.mGLSurfaceViewWeakRef = weakReference;
        }

        public void start() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.mEgl = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.mEglDisplay = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.mEgl.eglInitialize(this.mEglDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            GLSurfaceView gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (gLSurfaceView != null) {
                this.mEglConfig = gLSurfaceView.mEGLConfigChooser.chooseConfig(this.mEgl, this.mEglDisplay);
                this.mEglContext = gLSurfaceView.mEGLContextFactory.createContext(this.mEgl, this.mEglDisplay, this.mEglConfig);
            } else {
                this.mEglConfig = null;
                this.mEglContext = null;
            }
            EGLContext eGLContext = this.mEglContext;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.mEglContext = null;
                throwEglException("createContext");
            }
            this.mEglSurface = null;
        }

        public boolean createSurface() {
            if (this.mEgl == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.mEglDisplay == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.mEglConfig == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            destroySurfaceImp();
            GLSurfaceView gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (gLSurfaceView != null) {
                this.mEglSurface = gLSurfaceView.mEGLWindowSurfaceFactory.createWindowSurface(this.mEgl, this.mEglDisplay, this.mEglConfig, gLSurfaceView.getHolder());
            } else {
                this.mEglSurface = null;
            }
            EGLSurface eGLSurface = this.mEglSurface;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.mEgl.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            EGL10 egl10 = this.mEgl;
            EGLDisplay eGLDisplay = this.mEglDisplay;
            EGLSurface eGLSurface2 = this.mEglSurface;
            if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.mEglContext)) {
                return true;
            }
            logEglErrorAsWarning("EGLHelper", "eglMakeCurrent", this.mEgl.eglGetError());
            return false;
        }

        GL createGL() {
            GL gl = this.mEglContext.getGL();
            GLSurfaceView gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (gLSurfaceView == null) {
                return gl;
            }
            if (gLSurfaceView.mGLWrapper != null) {
                gl = gLSurfaceView.mGLWrapper.wrap(gl);
            }
            if ((gLSurfaceView.mDebugFlags & 3) != 0) {
                return GLDebugHelper.wrap(gl, (gLSurfaceView.mDebugFlags & 1) != 0 ? 1 : 0, (gLSurfaceView.mDebugFlags & 2) != 0 ? new LogWriter() : null);
            }
            return gl;
        }

        public int swap() {
            if (this.mEgl.eglSwapBuffers(this.mEglDisplay, this.mEglSurface)) {
                return 12288;
            }
            return this.mEgl.eglGetError();
        }

        public void destroySurface() {
            destroySurfaceImp();
        }

        private void destroySurfaceImp() {
            EGLSurface eGLSurface = this.mEglSurface;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                return;
            }
            this.mEgl.eglMakeCurrent(this.mEglDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            GLSurfaceView gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (gLSurfaceView != null) {
                gLSurfaceView.mEGLWindowSurfaceFactory.destroySurface(this.mEgl, this.mEglDisplay, this.mEglSurface);
            }
            this.mEglSurface = null;
        }

        public void finish() {
            if (this.mEglContext != null) {
                GLSurfaceView gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
                if (gLSurfaceView != null) {
                    gLSurfaceView.mEGLContextFactory.destroyContext(this.mEgl, this.mEglDisplay, this.mEglContext);
                }
                this.mEglContext = null;
            }
            EGLDisplay eGLDisplay = this.mEglDisplay;
            if (eGLDisplay != null) {
                this.mEgl.eglTerminate(eGLDisplay);
                this.mEglDisplay = null;
            }
        }

        private void throwEglException(String str) {
            throwEglException(str, this.mEgl.eglGetError());
        }

        public static void throwEglException(String str, int i) {
            throw new RuntimeException(formatEglError(str, i));
        }

        public static void logEglErrorAsWarning(String str, String str2, int i) {
            Log.w(str, formatEglError(str2, i));
        }
    }

    static class GLThread extends Thread {
        private boolean mDidDraw;
        private EglHelper mEglHelper;
        private boolean mExited;
        private boolean mFinishedCreatingEglSurface;
        private WeakReference<GLSurfaceView> mGLSurfaceViewWeakRef;
        private boolean mHasSurface;
        private boolean mHaveEglContext;
        private boolean mHaveEglSurface;
        private boolean mPaused;
        private boolean mRenderComplete;
        private boolean mRequestPaused;
        private boolean mRequestSwap;
        private boolean mShouldExit;
        private boolean mShouldReleaseEglContext;
        private boolean mSurfaceIsBad;
        private boolean mWaitingForSurface;
        private ArrayList<Runnable> mEventQueue = new ArrayList<>();
        private boolean mSizeChanged = true;
        private Runnable mFinishDrawingRunnable = null;
        private int mWidth = 0;
        private int mHeight = 0;
        private boolean mRequestRender = true;
        private int mRenderMode = 1;
        private boolean mWantRenderNotification = false;

        GLThread(WeakReference<GLSurfaceView> weakReference) {
            this.mGLSurfaceViewWeakRef = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                guardedRun();
            } catch (InterruptedException unused) {
            } finally {
                GLSurfaceView.sGLThreadManager.threadExiting(this);
            }
        }

        private void stopEglSurfaceLocked() {
            if (this.mHaveEglSurface) {
                this.mHaveEglSurface = false;
                this.mEglHelper.destroySurface();
            }
        }

        private void stopEglContextLocked() {
            if (this.mHaveEglContext) {
                this.mEglHelper.finish();
                this.mHaveEglContext = false;
                GLSurfaceView.sGLThreadManager.releaseEglContextLocked(this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:134:0x01ce A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x01da A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:138:0x01e4 A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x01f2 A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:143:0x01fc A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:147:0x020e A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:149:0x021a A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:152:0x0223 A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:154:0x022d  */
        /* JADX WARN: Code duplicated, block: B:156:0x0231 A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0022, B:4:0x0026, B:91:0x0150, B:93:0x015b, B:95:0x0163, B:96:0x0167, B:103:0x0177, B:104:0x0178, B:105:0x017c, B:112:0x018e, B:115:0x0193, B:117:0x0197, B:121:0x01a6, B:122:0x01b1, B:129:0x01c0, B:134:0x01ce, B:136:0x01da, B:138:0x01e4, B:141:0x01f2, B:143:0x01fc, B:145:0x0204, B:147:0x020e, B:149:0x021a, B:150:0x021e, B:152:0x0223, B:156:0x0231, B:157:0x023c, B:164:0x024b, B:179:0x027d, B:98:0x0169, B:99:0x0172, B:159:0x023e, B:160:0x0247, B:5:0x0027, B:7:0x002b, B:16:0x003c, B:18:0x0044, B:89:0x014d, B:19:0x0053, B:21:0x0059, B:23:0x0068, B:25:0x006c, B:27:0x0077, B:29:0x0080, B:31:0x0084, B:33:0x0089, B:35:0x008d, B:40:0x009f, B:38:0x0099, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00b1, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:55:0x00d0, B:56:0x00dd, B:58:0x00e1, B:60:0x00e8, B:62:0x00ee, B:66:0x00f6, B:68:0x00fc, B:70:0x0108, B:71:0x010f, B:72:0x0110, B:74:0x0114, B:76:0x0118, B:77:0x011e, B:79:0x0122, B:81:0x0126, B:82:0x0133, B:84:0x0139, B:85:0x013c, B:176:0x0271, B:175:0x0266, B:107:0x017e, B:108:0x0189, B:124:0x01b3, B:125:0x01bc), top: B:206:0x0022, inners: #1, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:158:0x023d  */
        /* JADX WARN: Code duplicated, block: B:165:0x024c  */
        /* JADX WARN: Code duplicated, block: B:166:0x024f  */
        /* JADX WARN: Code duplicated, block: B:168:0x0252  */
        /* JADX WARN: Code duplicated, block: B:200:0x0284 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:211:0x0255 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:215:0x025c A[SYNTHETIC] */
        private void guardedRun() throws InterruptedException {
            Runnable runnable;
            GLSurfaceView gLSurfaceView;
            int iSwap;
            GLSurfaceView gLSurfaceView2;
            GLSurfaceView gLSurfaceView3;
            boolean z;
            this.mEglHelper = new EglHelper(this.mGLSurfaceViewWeakRef);
            boolean z2 = false;
            this.mHaveEglContext = false;
            this.mHaveEglSurface = false;
            this.mWantRenderNotification = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            Runnable runnable2 = null;
            GL10 gl10 = null;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            int i = 0;
            int i2 = 0;
            Runnable runnableRemove = null;
            while (true) {
                try {
                    synchronized (GLSurfaceView.sGLThreadManager) {
                        while (true) {
                            if (this.mShouldExit) {
                                synchronized (GLSurfaceView.sGLThreadManager) {
                                    stopEglSurfaceLocked();
                                    stopEglContextLocked();
                                }
                                return;
                            }
                            if (!this.mEventQueue.isEmpty()) {
                                runnableRemove = this.mEventQueue.remove(z2 ? 1 : 0);
                                i2 = i2;
                                runnable = null;
                                break;
                            }
                            if (this.mPaused != this.mRequestPaused) {
                                z = this.mRequestPaused;
                                this.mPaused = this.mRequestPaused;
                                GLSurfaceView.sGLThreadManager.notifyAll();
                            } else {
                                z = false;
                            }
                            if (this.mShouldReleaseEglContext) {
                                stopEglSurfaceLocked();
                                stopEglContextLocked();
                                this.mShouldReleaseEglContext = z2;
                                z5 = true;
                            }
                            if (z3) {
                                stopEglSurfaceLocked();
                                stopEglContextLocked();
                                z3 = false;
                            }
                            if (z && this.mHaveEglSurface) {
                                stopEglSurfaceLocked();
                            }
                            if (z && this.mHaveEglContext) {
                                GLSurfaceView gLSurfaceView4 = this.mGLSurfaceViewWeakRef.get();
                                if (!(gLSurfaceView4 == null ? false : gLSurfaceView4.mPreserveEGLContextOnPause)) {
                                    stopEglContextLocked();
                                }
                            }
                            if (!this.mHasSurface && !this.mWaitingForSurface) {
                                if (this.mHaveEglSurface) {
                                    stopEglSurfaceLocked();
                                }
                                this.mWaitingForSurface = true;
                                this.mSurfaceIsBad = z2;
                                GLSurfaceView.sGLThreadManager.notifyAll();
                            }
                            if (this.mHasSurface && this.mWaitingForSurface) {
                                this.mWaitingForSurface = z2;
                                GLSurfaceView.sGLThreadManager.notifyAll();
                            }
                            if (z4) {
                                this.mWantRenderNotification = z2;
                                this.mRenderComplete = true;
                                GLSurfaceView.sGLThreadManager.notifyAll();
                                z4 = false;
                            }
                            if (this.mFinishDrawingRunnable != null) {
                                runnable2 = this.mFinishDrawingRunnable;
                                runnable = null;
                                this.mFinishDrawingRunnable = null;
                            } else {
                                runnable = null;
                            }
                            if (readyToDraw()) {
                                if (!this.mHaveEglContext) {
                                    if (z5) {
                                        z5 = false;
                                    } else {
                                        try {
                                            this.mEglHelper.start();
                                            this.mHaveEglContext = true;
                                            GLSurfaceView.sGLThreadManager.notifyAll();
                                            z6 = true;
                                        } catch (RuntimeException e) {
                                            GLSurfaceView.sGLThreadManager.releaseEglContextLocked(this);
                                            throw e;
                                        }
                                    }
                                }
                                if (this.mHaveEglContext && !this.mHaveEglSurface) {
                                    this.mHaveEglSurface = true;
                                    z7 = true;
                                    z8 = true;
                                    z9 = true;
                                }
                                if (this.mHaveEglSurface) {
                                    if (this.mSizeChanged) {
                                        i = this.mWidth;
                                        int i3 = this.mHeight;
                                        this.mWantRenderNotification = true;
                                        this.mSizeChanged = z2;
                                        i2 = i3;
                                        z7 = true;
                                        z9 = true;
                                    }
                                    this.mRequestRender = z2;
                                    if (this.mRequestSwap) {
                                        this.mRequestSwap = z2;
                                        z11 = true;
                                    }
                                    GLSurfaceView.sGLThreadManager.notifyAll();
                                    if (!this.mWantRenderNotification) {
                                        i2 = i2;
                                        break;
                                    } else {
                                        i2 = i2;
                                        z10 = true;
                                        break;
                                    }
                                }
                            } else if (runnable2 != null) {
                                Log.w(GLSurfaceView.TAG, "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                runnable2.run();
                                runnable2 = null;
                            }
                            GLSurfaceView.sGLThreadManager.wait();
                            z2 = false;
                        }
                    }
                    if (runnableRemove != null) {
                        runnableRemove.run();
                        runnableRemove = runnable;
                        i2 = i2;
                    } else {
                        if (z7) {
                            if (this.mEglHelper.createSurface()) {
                                synchronized (GLSurfaceView.sGLThreadManager) {
                                    this.mFinishedCreatingEglSurface = true;
                                    GLSurfaceView.sGLThreadManager.notifyAll();
                                }
                                z7 = false;
                                if (!z11) {
                                }
                                if (z8) {
                                    gl10 = (GL10) this.mEglHelper.createGL();
                                    z8 = false;
                                }
                                if (z6) {
                                    gLSurfaceView3 = this.mGLSurfaceViewWeakRef.get();
                                    if (gLSurfaceView3 != null) {
                                        gLSurfaceView3.mRenderer.onSurfaceCreated(gl10, this.mEglHelper.mEglConfig);
                                    }
                                    z6 = false;
                                }
                                if (z9) {
                                    gLSurfaceView2 = this.mGLSurfaceViewWeakRef.get();
                                    if (gLSurfaceView2 != null) {
                                        gLSurfaceView2.mRenderer.onSurfaceChanged(gl10, i, i2);
                                    }
                                    z9 = false;
                                }
                                gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
                                if (gLSurfaceView != null) {
                                    gLSurfaceView.mRenderer.onDrawFrame(gl10);
                                    this.mDidDraw = true;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                        runnable2 = null;
                                    }
                                }
                                if (this.mRenderMode != 1) {
                                    iSwap = this.mEglHelper.swap();
                                    if (iSwap == 12288) {
                                        if (iSwap != 12302) {
                                            EglHelper.logEglErrorAsWarning("GLThread", "eglSwapBuffers", iSwap);
                                            synchronized (GLSurfaceView.sGLThreadManager) {
                                                this.mSurfaceIsBad = true;
                                                GLSurfaceView.sGLThreadManager.notifyAll();
                                            }
                                        } else {
                                            z3 = true;
                                        }
                                    }
                                    z11 = false;
                                }
                                if (z10) {
                                    i2 = i2;
                                    z2 = false;
                                    z4 = true;
                                    z10 = false;
                                } else {
                                    i2 = i2;
                                    z2 = false;
                                }
                            } else {
                                synchronized (GLSurfaceView.sGLThreadManager) {
                                    this.mFinishedCreatingEglSurface = true;
                                    this.mSurfaceIsBad = true;
                                    GLSurfaceView.sGLThreadManager.notifyAll();
                                }
                                i2 = i2;
                                z2 = false;
                            }
                            synchronized (GLSurfaceView.sGLThreadManager) {
                                stopEglSurfaceLocked();
                                stopEglContextLocked();
                                throw th;
                            }
                        }
                        if (!z11 && this.mDidDraw) {
                            this.mDidDraw = false;
                            int iSwap2 = this.mEglHelper.swap();
                            if (iSwap2 == 12288) {
                                z2 = false;
                            } else if (iSwap2 != 12302) {
                                EglHelper.logEglErrorAsWarning("GLThread", "eglSwapBuffers", iSwap2);
                                synchronized (GLSurfaceView.sGLThreadManager) {
                                    this.mSurfaceIsBad = true;
                                    GLSurfaceView.sGLThreadManager.notifyAll();
                                }
                                z2 = false;
                            } else {
                                z2 = false;
                                z3 = true;
                            }
                            z11 = false;
                        } else {
                            if (z8) {
                                gl10 = (GL10) this.mEglHelper.createGL();
                                z8 = false;
                            }
                            if (z6) {
                                gLSurfaceView3 = this.mGLSurfaceViewWeakRef.get();
                                if (gLSurfaceView3 != null) {
                                    gLSurfaceView3.mRenderer.onSurfaceCreated(gl10, this.mEglHelper.mEglConfig);
                                }
                                z6 = false;
                            }
                            if (z9) {
                                gLSurfaceView2 = this.mGLSurfaceViewWeakRef.get();
                                if (gLSurfaceView2 != null) {
                                    gLSurfaceView2.mRenderer.onSurfaceChanged(gl10, i, i2);
                                }
                                z9 = false;
                            }
                            gLSurfaceView = this.mGLSurfaceViewWeakRef.get();
                            if (gLSurfaceView != null) {
                                gLSurfaceView.mRenderer.onDrawFrame(gl10);
                                this.mDidDraw = true;
                                if (runnable2 != null) {
                                    runnable2.run();
                                    runnable2 = null;
                                }
                            }
                            if (this.mRenderMode != 1) {
                                iSwap = this.mEglHelper.swap();
                                if (iSwap == 12288) {
                                    if (iSwap != 12302) {
                                        EglHelper.logEglErrorAsWarning("GLThread", "eglSwapBuffers", iSwap);
                                        synchronized (GLSurfaceView.sGLThreadManager) {
                                            this.mSurfaceIsBad = true;
                                            GLSurfaceView.sGLThreadManager.notifyAll();
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                }
                                z11 = false;
                            }
                            if (z10) {
                                i2 = i2;
                                z2 = false;
                                z4 = true;
                                z10 = false;
                            } else {
                                i2 = i2;
                                z2 = false;
                            }
                        }
                    }
                } catch (Throwable th) {
                    synchronized (GLSurfaceView.sGLThreadManager) {
                        stopEglSurfaceLocked();
                        stopEglContextLocked();
                        throw th;
                    }
                }
            }
        }

        public boolean ableToDraw() {
            return this.mHaveEglContext && this.mHaveEglSurface && readyToDraw();
        }

        private boolean readyToDraw() {
            return !this.mPaused && this.mHasSurface && !this.mSurfaceIsBad && this.mWidth > 0 && this.mHeight > 0 && (this.mRequestRender || this.mRenderMode == 1);
        }

        public void setRenderMode(int i) {
            if (i >= 0 && i <= 1) {
                synchronized (GLSurfaceView.sGLThreadManager) {
                    this.mRenderMode = i;
                    GLSurfaceView.sGLThreadManager.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public int getRenderMode() {
            int i;
            synchronized (GLSurfaceView.sGLThreadManager) {
                i = this.mRenderMode;
            }
            return i;
        }

        public void requestRender() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mRequestRender = true;
                GLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public void swapBuffers() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mRequestSwap = true;
                GLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public void requestRenderAndNotify(Runnable runnable) {
            synchronized (GLSurfaceView.sGLThreadManager) {
                if (Thread.currentThread() == this) {
                    return;
                }
                this.mWantRenderNotification = true;
                this.mRequestRender = true;
                this.mRenderComplete = false;
                this.mFinishDrawingRunnable = runnable;
                GLSurfaceView.sGLThreadManager.notifyAll();
            }
        }

        public void surfaceCreated() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mHasSurface = true;
                this.mFinishedCreatingEglSurface = false;
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (this.mWaitingForSurface && !this.mFinishedCreatingEglSurface && !this.mExited) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void surfaceDestroyed() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mHasSurface = false;
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.mWaitingForSurface && !this.mExited) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void onPause() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mRequestPaused = true;
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.mExited && !this.mPaused) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void onResume() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mRequestPaused = false;
                this.mRequestRender = true;
                this.mRenderComplete = false;
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.mExited && this.mPaused && !this.mRenderComplete) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void onWindowResize(int i, int i2) {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mWidth = i;
                this.mHeight = i2;
                this.mSizeChanged = true;
                this.mRequestRender = true;
                this.mRenderComplete = false;
                if (Thread.currentThread() == this) {
                    return;
                }
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.mExited && !this.mPaused && !this.mRenderComplete && ableToDraw()) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void requestExitAndWait() {
            synchronized (GLSurfaceView.sGLThreadManager) {
                this.mShouldExit = true;
                GLSurfaceView.sGLThreadManager.notifyAll();
                while (!this.mExited) {
                    try {
                        GLSurfaceView.sGLThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void requestReleaseEglContextLocked() {
            this.mShouldReleaseEglContext = true;
            GLSurfaceView.sGLThreadManager.notifyAll();
        }

        public void queueEvent(Runnable runnable) {
            if (runnable != null) {
                synchronized (GLSurfaceView.sGLThreadManager) {
                    this.mEventQueue.add(runnable);
                    GLSurfaceView.sGLThreadManager.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    static class LogWriter extends Writer {
        private StringBuilder mBuilder = new StringBuilder();

        LogWriter() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            flushBuilder();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            flushBuilder();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    flushBuilder();
                } else {
                    this.mBuilder.append(c);
                }
            }
        }

        private void flushBuilder() {
            if (this.mBuilder.length() > 0) {
                Log.v(GLSurfaceView.TAG, this.mBuilder.toString());
                StringBuilder sb = this.mBuilder;
                sb.delete(0, sb.length());
            }
        }
    }

    private void checkRenderThreadState() {
        if (this.mGLThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private static class GLThreadManager {
        private static String TAG = "GLThreadManager";

        private GLThreadManager() {
        }

        public synchronized void threadExiting(GLThread gLThread) {
            gLThread.mExited = true;
            notifyAll();
        }

        public void releaseEglContextLocked(GLThread gLThread) {
            notifyAll();
        }
    }
}
