package org.apache.tika.sax;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class StandardOrganizations {
    private static final Map organizations;

    static {
        TreeMap treeMap0 = new TreeMap();
        StandardOrganizations.organizations = treeMap0;
        treeMap0.put("3GPP", "3rd Generation Partnership Project");
        treeMap0.put("3GPP2", "3rd Generation Partnership Project 2");
        treeMap0.put("Accellera", "Accellera Organization");
        treeMap0.put("A4L", "Access for Learning Community (formerly known as the Schools Interoperability Framework)");
        treeMap0.put("AES", "Audio Engineering Society");
        treeMap0.put("AIIM", "Association for Information and Image Management");
        treeMap0.put("ASAM", "Association for Automation and Measuring Systems - Automotive technology");
        treeMap0.put("ASHRAE", "American Society of Heating, Refrigerating and Air-Conditioning Engineers (ASHRAE is an international organization, despite its name)");
        treeMap0.put("ASME", "formerly The American Society of Mechanical Engineers");
        treeMap0.put("ASTM", "ASTM (American Society for Testing and Materials) International");
        treeMap0.put("ATIS", "Alliance for Telecommunications Industry Solutions");
        treeMap0.put("AUTOSAR", "Automotive technology");
        treeMap0.put("BIPM, CGPM, and CIPM", "Bureau International des Poids et Mesures and the related organizations established under the Metre Convention of 1875.");
        treeMap0.put("CableLabs", "Cable Television Laboratories");
        treeMap0.put("CCSDS", "Consultative Committee for Space Data Sciences");
        treeMap0.put("CISPR", "International Special Committee on Radio Interference");
        treeMap0.put("CFA", "Compact flash association");
        treeMap0.put("DCMI", "Dublin Core Metadata Initiative");
        treeMap0.put("DMTF", "Distributed Management Task Force");
        treeMap0.put("Ecma International", "Ecma International (previously called ECMA)");
        treeMap0.put("EKOenergy", "EKOenergy Network managed by environmental NGOs");
        treeMap0.put("FAI", "Fédération Aéronautique Internationale");
        treeMap0.put("GlobalPlatform", "Secure element and TEE standards");
        treeMap0.put("GS1", "Global supply chain standards (identification numbers, barcodes, electronic commerce transactions, RFID)");
        treeMap0.put("HGI", "Home Gateway Initiative");
        treeMap0.put("HFSB", "Hedge Fund Standards Board");
        treeMap0.put("IATA", "International Air Transport Association");
        treeMap0.put("IAU*", "International Arabic Union");
        treeMap0.put("ICAO", "International Civil Aviation Organization");
        treeMap0.put("IEC", "International Electrotechnical Commission");
        treeMap0.put("IEEE", "Institute of Electrical and Electronics Engineers");
        treeMap0.put("IEEE-SA", "IEEE Standards Association");
        treeMap0.put("IETF", "Internet Engineering Task Force");
        treeMap0.put("IFOAM", "International Federation of Organic Agriculture Movements");
        treeMap0.put("IFSWF", "International Forum of Sovereign Wealth Funds");
        treeMap0.put("IMO", "International Maritime Organization");
        treeMap0.put("IMS", "IMS Global Learning Consortium");
        treeMap0.put("ISO", "International Organization for Standardization");
        treeMap0.put("IPTC", "International Press Telecommunications Council");
        treeMap0.put("ITU", "The International Telecommunication Union");
        treeMap0.put("ITU-R", "ITU Radiocommunications Sector (formerly known as CCIR)");
        treeMap0.put("CCIR", "Comité Consultatif International pour la Radio, a forerunner of the ITU-R");
        treeMap0.put("ITU-T", "ITU Telecommunications Sector (formerly known as CCITT)");
        treeMap0.put("CCITT", "Comité Consultatif International Téléphonique et Télégraphique, renamed ITU-T in 1993");
        treeMap0.put("ITU-D", "ITU Telecom Development (formerly known as BDT)");
        treeMap0.put("BDT", "Bureau de développement des télécommunications, renamed ITU-D");
        treeMap0.put("IUPAC", "International Union of Pure and Applied Chemistry");
        treeMap0.put("Liberty Alliance", "Liberty Alliance");
        treeMap0.put("Media Grid", "Media Grid Standards Organization");
        treeMap0.put("NACE International", "Formerly known as National Association of Corrosion Engineers");
        treeMap0.put("OASIS", "Organization for the Advancement of Structured Information Standards");
        treeMap0.put("OGC", "Open Geospatial Consortium");
        treeMap0.put("OHICC", "Organization of Hotel Industry Classification & Certification");
        treeMap0.put("OMA", "Open Mobile Alliance");
        treeMap0.put("OMG", "Object Management Group");
        treeMap0.put("OGF", "Open Grid Forum (merger of Global Grid Forum (GGF) and Enterprise Grid Alliance (EGA))");
        treeMap0.put("GGF", "Global Grid Forum");
        treeMap0.put("EGA", "Enterprise Grid Alliance");
        treeMap0.put("OpenTravel Alliance", "OpenTravel Alliance (previously known as OTA)");
        treeMap0.put("OTA", "OpenTravel Alliance");
        treeMap0.put("OSGi", "OSGi Alliance");
        treeMap0.put("PESC", "P20 Education Standards Council[1]");
        treeMap0.put("SAI", "Social Accountability International");
        treeMap0.put("SDA", "Secure Digital Association");
        treeMap0.put("SNIA", "Storage Networking Industry Association");
        treeMap0.put("SMPTE", "Society of Motion Picture and Television Engineers");
        treeMap0.put("SSDA", "Solid State Drive Alliance");
        treeMap0.put("The Open Group", "The Open Group");
        treeMap0.put("TIA", "Telecommunications Industry Association");
        treeMap0.put("TM Forum", "Telemanagement Forum");
        treeMap0.put("UIC", "International Union of Railways");
        treeMap0.put("UL", "Underwriters Laboratories");
        treeMap0.put("UPU", "Universal Postal Union");
        treeMap0.put("WMO", "World Meteorological Organization");
        treeMap0.put("W3C", "World Wide Web Consortium");
        treeMap0.put("WSA", "Website Standards Association");
        treeMap0.put("WHO", "World Health Organization");
        treeMap0.put("XSF", "The XMPP Standards Foundation");
        treeMap0.put("FAO", "Food and Agriculture Organization");
        treeMap0.put("ARSO", "African Regional Organization for Standarization");
        treeMap0.put("SADCSTAN", "Southern African Development Community (SADC) Cooperation in Standarization");
        treeMap0.put("COPANT", "Pan American Standards Commission");
        treeMap0.put("AMN", "MERCOSUR Standardization Association");
        treeMap0.put("CROSQ", "CARICOM Regional Organization for Standards and Quality");
        treeMap0.put("AAQG", "America\'s Aerospace Quality Group");
        treeMap0.put("PASC", "Pacific Area Standards Congress");
        treeMap0.put("ACCSQ", "ASEAN Consultative Committee for Standards and Quality");
        treeMap0.put("RoyalCert", "RoyalCert International Registrars");
        treeMap0.put("CEN", "European Committee for Standardization");
        treeMap0.put("CENELEC", "European Committee for Electrotechnical Standardization");
        treeMap0.put("URS", "United Registrar of Systems, UK");
        treeMap0.put("ETSI", "European Telecommunications Standards Institute");
        treeMap0.put("EASC", "Euro-Asian Council for Standardization, Metrology and Certification");
        treeMap0.put("IRMM", "Institute for Reference Materials and Measurements (European Union)");
        treeMap0.put("AIDMO", "Arab Industrial Development and Mining Organization");
        treeMap0.put("IAU", "International Arabic Union");
        treeMap0.put("BSI", "British Standards Institution aka BSI Group");
        treeMap0.put("DStan", "UK Defence Standardization");
        treeMap0.put("ANSI", "American National Standards Institute");
        treeMap0.put("ACI", "American Concrete Institute");
        treeMap0.put("NIST", "National Institute of Standards and Technology");
    }

    public static Map getOrganizations() {
        return StandardOrganizations.organizations;
    }

    public static String getOrganzationsRegex() {
        Set set0 = StandardOrganizations.organizations.keySet();
        StringBuilder stringBuilder0 = new StringBuilder();
        Iterator iterator0 = set0.iterator();
        if(iterator0.hasNext()) {
            while(true) {
                Object object0 = iterator0.next();
                stringBuilder0.append(((CharSequence)object0));
                if(!iterator0.hasNext()) {
                    break;
                }
                stringBuilder0.append("|");
            }
        }
        return "(" + stringBuilder0.toString() + ")";
    }
}

