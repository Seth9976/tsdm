package org.apache.tika.sax;

public class StandardReference {
    public static class StandardReferenceBuilder {
        private final String identifier;
        private final String mainOrganization;
        private double score;
        private String secondOrganization;
        private String separator;

        public StandardReferenceBuilder(String s, String s1) {
            this.mainOrganization = s;
            this.separator = null;
            this.secondOrganization = null;
            this.identifier = s1;
            this.score = 0.0;
        }

        public StandardReference build() {
            return new StandardReference(this.mainOrganization, this.separator, this.secondOrganization, this.identifier, this.score, 0);
        }

        public StandardReferenceBuilder setScore(double f) {
            this.score = f;
            return this;
        }

        public StandardReferenceBuilder setSecondOrganization(String s, String s1) {
            this.separator = s;
            this.secondOrganization = s1;
            return this;
        }
    }

    private String identifier;
    private String mainOrganization;
    private double score;
    private String secondOrganization;
    private String separator;

    private StandardReference(String s, String s1, String s2, String s3, double f) {
        this.mainOrganization = s;
        this.separator = s1;
        this.secondOrganization = s2;
        this.identifier = s3;
        this.score = f;
    }

    public StandardReference(String s, String s1, String s2, String s3, double f, int v) {
        this(s, s1, s2, s3, f);
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public String getMainOrganizationAcronym() {
        return this.mainOrganization;
    }

    public double getScore() {
        return this.score;
    }

    public String getSecondOrganizationAcronym() {
        return this.secondOrganization;
    }

    public String getSeparator() {
        return this.separator;
    }

    public void setIdentifier(String s) {
        this.identifier = s;
    }

    public void setMainOrganizationAcronym(String s) {
        this.mainOrganization = s;
    }

    public void setScore(double f) {
        this.score = f;
    }

    public void setSecondOrganizationAcronym(String s) {
        this.secondOrganization = s;
    }

    public void setSeparator(String s) {
        this.separator = s;
    }

    @Override
    public String toString() {
        return (this.separator == null || this.separator.isEmpty() ? this.mainOrganization : this.mainOrganization + this.separator + this.secondOrganization) + " " + this.identifier;
    }
}

