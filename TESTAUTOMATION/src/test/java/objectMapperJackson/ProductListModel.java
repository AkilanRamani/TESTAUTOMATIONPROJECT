package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonTypeName("S")
public class ProductListModel {
	
	  private String productType;
      private String base;
      private String groupCode;
      private String bulkType;
      private String spBasedOn;
      private String applyFor;
      private String refOutlet;
      private String refArea;
      private String catCode;
      private String catValueCode;
      private String itemCode;
      private boolean isChildItems;
      private boolean hstock;
      private String catName;

      // Getters and setters
      public String getProductType() {
          return productType;
      }

      public void setProductType(String productType) {
          this.productType = productType;
      }

      public String getBase() {
          return base;
      }

      public void setBase(String base) {
          this.base = base;
      }

      public String getGroupCode() {
          return groupCode;
      }

      public void setGroupCode(String groupCode) {
          this.groupCode = groupCode;
      }

      public String getBulkType() {
          return bulkType;
      }

      public void setBulkType(String bulkType) {
          this.bulkType = bulkType;
      }

      public String getSpBasedOn() {
          return spBasedOn;
      }

      public void setSpBasedOn(String spBasedOn) {
          this.spBasedOn = spBasedOn;
      }

      public String getApplyFor() {
          return applyFor;
      }

      public void setApplyFor(String applyFor) {
          this.applyFor = applyFor;
      }

      public String getRefOutlet() {
          return refOutlet;
      }

      public void setRefOutlet(String refOutlet) {
          this.refOutlet = refOutlet;
      }

      public String getRefArea() {
          return refArea;
      }

      public void setRefArea(String refArea) {
          this.refArea = refArea;
      }

      public String getCatCode() {
          return catCode;
      }

      public void setCatCode(String catCode) {
          this.catCode = catCode;
      }

      public String getCatValueCode() {
          return catValueCode;
      }

      public void setCatValueCode(String catValueCode) {
          this.catValueCode = catValueCode;
      }

      public String getItemCode() {
          return itemCode;
      }

      public void setItemCode(String itemCode) {
          this.itemCode = itemCode;
      }

      public boolean isChildItems() {
          return isChildItems;
      }

      public void setChildItems(boolean childItems) {
          isChildItems = childItems;
      }

      public boolean isHstock() {
          return hstock;
      }

      public void setHstock(boolean hstock) {
          this.hstock = hstock;
      }

      public String getCatName() {
          return catName;
      }

      public void setCatName(String catName) {
          this.catName = catName;
      }

     
      }
  


