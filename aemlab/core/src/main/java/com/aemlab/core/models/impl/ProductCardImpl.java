package com.aemlab.core.models.impl;

import com.aemlab.core.models.ProductCard;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Model(adaptables = Resource.class, adapters = ProductCard.class)
public class ProductCardImpl implements ProductCard {

//    @ScriptVariable
//    Page currentPage;

    @Self
    Resource currentResource;

    @Override
    public List<Map<String,String>> getProductFeatures() {
      List<Map<String,String>> productFeatures = new ArrayList<>();

      try{
          Resource features = currentResource.getChild("features");
          for(Resource feature : features.getChildren()){
              Map<String,String> details =  new HashMap<>();
              details.put("icon",feature.getValueMap().get("icon",String.class));
              details.put("freeText",feature.getValueMap().get("freeText", String.class));
              productFeatures.add(details);
          }
      }catch (Exception e){
          throw e;
      }
        return productFeatures;
    }
}
