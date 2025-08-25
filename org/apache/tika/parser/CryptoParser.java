package org.apache.tika.parser;

import java.io.InputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

public abstract class CryptoParser extends DelegatingParser {
    private final Provider provider;
    private static final long serialVersionUID = 0xCF511872F8BB12DDL;
    private final String transformation;
    private final Set types;

    public CryptoParser(String s, Provider provider0, Set set0) {
        this.transformation = s;
        this.provider = provider0;
        this.types = set0;
    }

    public CryptoParser(String s, Set set0) {
        this(s, null, set0);
    }

    @Override  // org.apache.tika.parser.DelegatingParser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.types;
    }

    @Override  // org.apache.tika.parser.DelegatingParser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        try {
            Cipher cipher0 = this.provider == null ? Cipher.getInstance(this.transformation) : Cipher.getInstance(this.transformation, this.provider);
            Key key0 = (Key)parseContext0.get(Key.class);
            if(key0 == null) {
                throw new EncryptedDocumentException("No decryption key provided");
            }
            AlgorithmParameters algorithmParameters0 = (AlgorithmParameters)parseContext0.get(AlgorithmParameters.class);
            SecureRandom secureRandom0 = (SecureRandom)parseContext0.get(SecureRandom.class);
            if(algorithmParameters0 != null && secureRandom0 != null) {
                cipher0.init(2, key0, algorithmParameters0, secureRandom0);
            }
            else if(algorithmParameters0 != null) {
                cipher0.init(2, key0, algorithmParameters0);
            }
            else if(secureRandom0 == null) {
                cipher0.init(2, key0);
            }
            else {
                cipher0.init(2, key0, secureRandom0);
            }
            super.parse(new CipherInputStream(inputStream0, cipher0), contentHandler0, metadata0, parseContext0);
            return;
        }
        catch(GeneralSecurityException generalSecurityException0) {
        }
        throw new TikaException("Unable to decrypt document stream", generalSecurityException0);
    }
}

