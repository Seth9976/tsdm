package org.apache.tika.sax;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.pipes.pipesiterator.fs.a;

public class StandardsText {
    private static final String REGEX_APPLICABLE_DOCUMENTS = "(?i:.*APPLICABLE\\sDOCUMENTS|REFERENCE|STANDARD|REQUIREMENT|GUIDELINE|COMPLIANCE.*)";
    private static final String REGEX_FALLBACK = "\\(?(?<mainOrganization>[A-Z]\\w{1,64}+)\\)?((\\s?(?<separator>\\/)\\s?)(\\w{1,64}+\\s)*\\(?(?<secondOrganization>[A-Z]\\w{1,64}+)\\)?)?(\\s(?i:Publication|Standard))?(-|\\s)?(?<identifier>([0-9]{3,64}+|([A-Z]{1,64}+(-|_|\\.)?[0-9]{2,64}+))((-|_|\\.)?[A-Z0-9]{1,64}+){0,64}+)";
    private static final String REGEX_HEADER = "(\\d{1,10}+\\.(\\d{1,10}+\\.?){0,10}+)\\p{Blank}+([A-Z]{1,64}+(\\s[A-Z]{1,64}+){0,256}+){5,10}+";
    private static final String REGEX_IDENTIFIER = "(?<identifier>([0-9]{3,64}+|([A-Z]{1,64}+(-|_|\\.)?[0-9]{2,64}+))((-|_|\\.)?[A-Z0-9]{1,64}+){0,64}+)";
    private static final String REGEX_ORGANIZATION = null;
    private static final String REGEX_STANDARD = null;
    private static final String REGEX_STANDARD_TYPE = "(\\s(?i:Publication|Standard))";

    // 去混淆评级： 低(33)
    static {
        StandardsText.REGEX_ORGANIZATION = "(3GPP|3GPP2|A4L|AAQG|ACCSQ|ACI|AES|AIDMO|AIIM|AMN|ANSI|ARSO|ASAM|ASHRAE|ASME|ASTM|ATIS|AUTOSAR|Accellera|BDT|BIPM, CGPM, and CIPM|BSI|CCIR|CCITT|CCSDS|CEN|CENELEC|CFA|CISPR|COPANT|CROSQ|CableLabs|DCMI|DMTF|DStan|EASC|EGA|EKOenergy|ETSI|Ecma International|FAI|FAO|GGF|GS1|GlobalPlatform|HFSB|HGI|IATA|IAU|IAU*|ICAO|IEC|IEEE|IEEE-SA|IETF|IFOAM|IFSWF|IMO|IMS|IPTC|IRMM|ISO|ITU|ITU-D|ITU-R|ITU-T|IUPAC|Liberty Alliance|Media Grid|NACE International|NIST|OASIS|OGC|OGF|OHICC|OMA|OMG|OSGi|OTA|OpenTravel Alliance|PASC|PESC|RoyalCert|SADCSTAN|SAI|SDA|SMPTE|SNIA|SSDA|TIA|TM Forum|The Open Group|UIC|UL|UPU|URS|W3C|WHO|WMO|WSA|XSF)";
        StandardsText.REGEX_STANDARD = ".*(3GPP|3GPP2|A4L|AAQG|ACCSQ|ACI|AES|AIDMO|AIIM|AMN|ANSI|ARSO|ASAM|ASHRAE|ASME|ASTM|ATIS|AUTOSAR|Accellera|BDT|BIPM, CGPM, and CIPM|BSI|CCIR|CCITT|CCSDS|CEN|CENELEC|CFA|CISPR|COPANT|CROSQ|CableLabs|DCMI|DMTF|DStan|EASC|EGA|EKOenergy|ETSI|Ecma International|FAI|FAO|GGF|GS1|GlobalPlatform|HFSB|HGI|IATA|IAU|IAU*|ICAO|IEC|IEEE|IEEE-SA|IETF|IFOAM|IFSWF|IMO|IMS|IPTC|IRMM|ISO|ITU|ITU-D|ITU-R|ITU-T|IUPAC|Liberty Alliance|Media Grid|NACE International|NIST|OASIS|OGC|OGF|OHICC|OMA|OMG|OSGi|OTA|OpenTravel Alliance|PASC|PESC|RoyalCert|SADCSTAN|SAI|SDA|SMPTE|SNIA|SSDA|TIA|TM Forum|The Open Group|UIC|UL|UPU|URS|W3C|WHO|WMO|WSA|XSF).+(3GPP|3GPP2|A4L|AAQG|ACCSQ|ACI|AES|AIDMO|AIIM|AMN|ANSI|ARSO|ASAM|ASHRAE|ASME|ASTM|ATIS|AUTOSAR|Accellera|BDT|BIPM, CGPM, and CIPM|BSI|CCIR|CCITT|CCSDS|CEN|CENELEC|CFA|CISPR|COPANT|CROSQ|CableLabs|DCMI|DMTF|DStan|EASC|EGA|EKOenergy|ETSI|Ecma International|FAI|FAO|GGF|GS1|GlobalPlatform|HFSB|HGI|IATA|IAU|IAU*|ICAO|IEC|IEEE|IEEE-SA|IETF|IFOAM|IFSWF|IMO|IMS|IPTC|IRMM|ISO|ITU|ITU-D|ITU-R|ITU-T|IUPAC|Liberty Alliance|Media Grid|NACE International|NIST|OASIS|OGC|OGF|OHICC|OMA|OMG|OSGi|OTA|OpenTravel Alliance|PASC|PESC|RoyalCert|SADCSTAN|SAI|SDA|SMPTE|SNIA|SSDA|TIA|TM Forum|The Open Group|UIC|UL|UPU|URS|W3C|WHO|WMO|WSA|XSF)?.*";
    }

    public static ArrayList extractStandardReferences(String s, double f) {
        return StandardsText.findStandards(s, StandardsText.findHeaders(s), f);
    }

    private static Map findHeaders(String s) {
        Map map0 = new TreeMap();
        Matcher matcher0 = Pattern.compile("(\\d{1,10}+\\.(\\d{1,10}+\\.?){0,10}+)\\p{Blank}+([A-Z]{1,64}+(\\s[A-Z]{1,64}+){0,256}+){5,10}+").matcher(s);
        while(matcher0.find()) {
            ((TreeMap)map0).put(matcher0.start(), matcher0.group());
        }
        return map0;
    }

    private static ArrayList findStandards(String s, Map map0, double f) {
        ArrayList arrayList0 = new ArrayList();
        Matcher matcher0 = Pattern.compile("\\(?(?<mainOrganization>[A-Z]\\w{1,64}+)\\)?((\\s?(?<separator>\\/)\\s?)(\\w{1,64}+\\s)*\\(?(?<secondOrganization>[A-Z]\\w{1,64}+)\\)?)?(\\s(?i:Publication|Standard))?(-|\\s)?(?<identifier>([0-9]{3,64}+|([A-Z]{1,64}+(-|_|\\.)?[0-9]{2,64}+))((-|_|\\.)?[A-Z0-9]{1,64}+){0,64}+)").matcher(s);
        while(matcher0.find()) {
            StandardReferenceBuilder standardReference$StandardReferenceBuilder0 = new StandardReferenceBuilder(a.a(matcher0), a.j(matcher0)).setSecondOrganization(a.k(matcher0), a.l(matcher0));
            double f1 = matcher0.group().matches(".*(3GPP|3GPP2|A4L|AAQG|ACCSQ|ACI|AES|AIDMO|AIIM|AMN|ANSI|ARSO|ASAM|ASHRAE|ASME|ASTM|ATIS|AUTOSAR|Accellera|BDT|BIPM, CGPM, and CIPM|BSI|CCIR|CCITT|CCSDS|CEN|CENELEC|CFA|CISPR|COPANT|CROSQ|CableLabs|DCMI|DMTF|DStan|EASC|EGA|EKOenergy|ETSI|Ecma International|FAI|FAO|GGF|GS1|GlobalPlatform|HFSB|HGI|IATA|IAU|IAU*|ICAO|IEC|IEEE|IEEE-SA|IETF|IFOAM|IFSWF|IMO|IMS|IPTC|IRMM|ISO|ITU|ITU-D|ITU-R|ITU-T|IUPAC|Liberty Alliance|Media Grid|NACE International|NIST|OASIS|OGC|OGF|OHICC|OMA|OMG|OSGi|OTA|OpenTravel Alliance|PASC|PESC|RoyalCert|SADCSTAN|SAI|SDA|SMPTE|SNIA|SSDA|TIA|TM Forum|The Open Group|UIC|UL|UPU|URS|W3C|WHO|WMO|WSA|XSF).+(3GPP|3GPP2|A4L|AAQG|ACCSQ|ACI|AES|AIDMO|AIIM|AMN|ANSI|ARSO|ASAM|ASHRAE|ASME|ASTM|ATIS|AUTOSAR|Accellera|BDT|BIPM, CGPM, and CIPM|BSI|CCIR|CCITT|CCSDS|CEN|CENELEC|CFA|CISPR|COPANT|CROSQ|CableLabs|DCMI|DMTF|DStan|EASC|EGA|EKOenergy|ETSI|Ecma International|FAI|FAO|GGF|GS1|GlobalPlatform|HFSB|HGI|IATA|IAU|IAU*|ICAO|IEC|IEEE|IEEE-SA|IETF|IFOAM|IFSWF|IMO|IMS|IPTC|IRMM|ISO|ITU|ITU-D|ITU-R|ITU-T|IUPAC|Liberty Alliance|Media Grid|NACE International|NIST|OASIS|OGC|OGF|OHICC|OMA|OMG|OSGi|OTA|OpenTravel Alliance|PASC|PESC|RoyalCert|SADCSTAN|SAI|SDA|SMPTE|SNIA|SSDA|TIA|TM Forum|The Open Group|UIC|UL|UPU|URS|W3C|WHO|WMO|WSA|XSF)?.*") ? 0.5 : 0.25;
            if(matcher0.group().matches(".*(\\s(?i:Publication|Standard)).*")) {
                f1 += 0.25;
            }
            Iterator iterator0 = map0.entrySet().iterator();
            boolean z = false;
            int v = 0;
            int v1 = 0;
            while(iterator0.hasNext() && !z) {
                Object object0 = iterator0.next();
                int v2 = (int)(((Integer)((Map.Entry)object0).getKey()));
                if(v2 > matcher0.start()) {
                    z = true;
                }
                int v3 = v1;
                v1 = v2;
                v = v3;
            }
            if(((String)map0.get(v)) != null && ((String)map0.get(v)).matches("(?i:.*APPLICABLE\\sDOCUMENTS|REFERENCE|STANDARD|REQUIREMENT|GUIDELINE|COMPLIANCE.*)")) {
                f1 += 0.25;
            }
            standardReference$StandardReferenceBuilder0.setScore(f1);
            if(f1 >= f) {
                arrayList0.add(standardReference$StandardReferenceBuilder0.build());
            }
        }
        return arrayList0;
    }
}

