import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionIterator;
import ghidra.program.model.listing.FunctionManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

public class ExportCppPseudocode extends GhidraScript {
    private static final int MAX_FUNCS = 500; // 0 = all functions

    @Override
    protected void run() throws Exception {
        File outDir = new File("/content/cpp_pseudocode");
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new RuntimeException("Failed to create output directory: " + outDir);
        }

        DecompInterface ifc = new DecompInterface();
        ifc.openProgram(currentProgram);

        FunctionManager fm = currentProgram.getFunctionManager();
        FunctionIterator funcs = fm.getFunctions(true);

        int count = 0;
        while (funcs.hasNext() && !monitor.isCancelled()) {
            if (MAX_FUNCS > 0 && count >= MAX_FUNCS) {
                break;
            }
            Function func = funcs.next();
            DecompileResults res = ifc.decompileFunction(func, 30, monitor);
            if (res != null && res.decompileCompleted() && res.getDecompiledFunction() != null) {
                String cCode = res.getDecompiledFunction().getC();
                if (cCode != null && !cCode.isEmpty()) {
                    String safeName = func.getName().replaceAll("[^A-Za-z0-9._-]", "_");
                    if (safeName.length() > 60) {
                        safeName = safeName.substring(0, 60);
                    }
                    String addrStr = func.getEntryPoint().toString().replaceAll("[^A-Za-z0-9._-]", "_");
                    String fileName = String.format("%05d_%s_%s.cpp", count, safeName, addrStr);
                    File outFile = new File(outDir, fileName);
                    try (Writer w = new OutputStreamWriter(new FileOutputStream(outFile), StandardCharsets.UTF_8)) {
                        w.write(cCode);
                    }
                    count++;
                }
            }
        }
        ifc.dispose();
        println("Exported " + count + " C/C++ pseudocode file(s) to " + outDir.getAbsolutePath());
    }
}
