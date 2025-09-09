package com.poligran.project;

/**
 * Contiene información básica de un vendedor.
 */
public class SalesmanInfo {
    private final String docType;
    private final String docNumber;
    private final String firstNames;
    private final String lastNames;

    public SalesmanInfo(String docType, String docNumber, String firstNames, String lastNames) {
        this.docType = docType;
        this.docNumber = docNumber;
        this.firstNames = firstNames;
        this.lastNames = lastNames;
    }

    public String getDocType() { return docType; }
    public String getDocNumber() { return docNumber; }
    public String getFirstNames() { return firstNames; }
    public String getLastNames() { return lastNames; }

    public String key() {
        return docType + ";" + docNumber;
    }
}
