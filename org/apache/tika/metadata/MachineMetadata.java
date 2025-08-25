package org.apache.tika.metadata;

public interface MachineMetadata {
    public static final class Endian {
        public static final Endian BIG;
        public static final Endian LITTLE;
        private final boolean msb;
        private final String name;

        static {
            Endian.LITTLE = new Endian("Little", false);
            Endian.BIG = new Endian("Big", true);
        }

        private Endian(String s, boolean z) {
            this.name = s;
            this.msb = z;
        }

        public static String a(Endian machineMetadata$Endian0) [...] // 潜在的解密器

        // 去混淆评级： 低(20)
        public String getMSB() {
            return this.msb ? "MSB" : "LSB";
        }

        public String getName() {
            return this.name;
        }

        public boolean isMSB() {
            return this.msb;
        }
    }

    public static final Property ARCHITECTURE_BITS = null;
    public static final Property ENDIAN = null;
    public static final String MACHINE_ALPHA = "Alpha";
    public static final String MACHINE_ARM = "ARM";
    public static final String MACHINE_EFI = "EFI";
    public static final String MACHINE_IA_64 = "IA-64";
    public static final String MACHINE_M32R = "M32R";
    public static final String MACHINE_M68K = "Motorola-68000";
    public static final String MACHINE_M88K = "Motorola-88000";
    public static final String MACHINE_MIPS = "MIPS";
    public static final String MACHINE_PPC = "PPC";
    public static final String MACHINE_S370 = "S370";
    public static final String MACHINE_S390 = "S390";
    public static final String MACHINE_SH3 = "SH3";
    public static final String MACHINE_SH4 = "SH4";
    public static final String MACHINE_SH5 = "SH5";
    public static final String MACHINE_SPARC = "SPARC";
    public static final Property MACHINE_TYPE = null;
    public static final String MACHINE_UNKNOWN = "Unknown";
    public static final String MACHINE_VAX = "Vax";
    public static final String MACHINE_x86_32 = "x86-32";
    public static final String MACHINE_x86_64 = "x86-64";
    public static final Property PLATFORM = null;
    public static final String PLATFORM_AIX = "AIX";
    public static final String PLATFORM_ARM = "ARM";
    public static final String PLATFORM_EMBEDDED = "Embedded";
    public static final String PLATFORM_FREEBSD = "FreeBSD";
    public static final String PLATFORM_HPUX = "HP-UX";
    public static final String PLATFORM_IRIX = "IRIX";
    public static final String PLATFORM_LINUX = "Linux";
    public static final String PLATFORM_NETBSD = "NetBSD";
    public static final String PLATFORM_SOLARIS = "Solaris";
    public static final String PLATFORM_SYSV = "System V";
    public static final String PLATFORM_TRU64 = "Tru64";
    public static final String PLATFORM_WINDOWS = "Windows";
    public static final String PREFIX = "machine:";

    static {
        MachineMetadata.ARCHITECTURE_BITS = Property.internalClosedChoise("machine:architectureBits", new String[]{"8", "16", "32", "64"});
        MachineMetadata.PLATFORM = Property.internalClosedChoise("machine:platform", new String[]{"System V", "HP-UX", "NetBSD", "Linux", "Solaris", "AIX", "IRIX", "FreeBSD", "Tru64", "ARM", "Embedded", "Windows"});
        MachineMetadata.MACHINE_TYPE = Property.internalClosedChoise("machine:machineType", new String[]{"x86-32", "x86-64", "IA-64", "SPARC", "Motorola-68000", "Motorola-88000", "MIPS", "PPC", "S370", "S390", "ARM", "Vax", "Alpha", "EFI", "M32R", "SH3", "SH4", "SH5", "Unknown"});
        MachineMetadata.ENDIAN = Property.internalClosedChoise("machine:endian", new String[]{"Little", "Big"});
    }
}

