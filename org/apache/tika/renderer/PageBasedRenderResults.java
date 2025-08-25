package org.apache.tika.renderer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.metadata.TikaPagedText;

public class PageBasedRenderResults extends RenderResults {
    Map results;

    public PageBasedRenderResults(TemporaryResources temporaryResources0) {
        super(temporaryResources0);
        this.results = new HashMap();
    }

    @Override  // org.apache.tika.renderer.RenderResults
    public void add(RenderResult renderResult0) {
        Integer integer0 = renderResult0.getMetadata().getInt(TikaPagedText.PAGE_NUMBER);
        if(integer0 != null) {
            List list0 = (List)this.results.get(integer0);
            if(list0 == null) {
                list0 = new ArrayList();
                this.results.put(integer0, list0);
            }
            list0.add(renderResult0);
        }
        super.add(renderResult0);
    }

    public List getPage(int v) {
        return (List)this.results.get(v);
    }
}

