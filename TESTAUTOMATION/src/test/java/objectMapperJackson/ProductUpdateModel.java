package objectMapperJackson;

import java.util.List;

public class ProductUpdateModel {
	
	private String applicableFor;
    private List<String> columnsHeaders;
    private List<UpdatedItem> updatedItems;
    private int outletId;

    // Getters and Setters
    public String getApplicableFor() {
        return applicableFor;
    }

    public void setApplicableFor(String applicableFor) {
        this.applicableFor = applicableFor;
    }

    public List<String> getColumnsHeaders() {
        return columnsHeaders;
    }

    public void setColumnsHeaders(List<String> columnsHeaders) {
        this.columnsHeaders = columnsHeaders;
    }

    public List<UpdatedItem> getUpdatedItems() {
        return updatedItems;
    }

    public void setUpdatedItems(List<UpdatedItem> updatedItems) {
        this.updatedItems = updatedItems;
    }

    public int getOutletId() {
        return outletId;
    }

    public void setOutletId(int outletId) {
        this.outletId = outletId;
    }

    // Nested class for UpdatedItem
    public static class UpdatedItem {
        public double getGRIND_PER() {
			return GRIND_PER;
		}
		public void setGRIND_PER(double gRIND_PER) {
			GRIND_PER = gRIND_PER;
		}
		public int getHQ_ITEM_CODE() {
			return HQ_ITEM_CODE;
		}
		public void setHQ_ITEM_CODE(int hQ_ITEM_CODE) {
			HQ_ITEM_CODE = hQ_ITEM_CODE;
		}
		public String getHQ_MFR_CODE() {
			return HQ_MFR_CODE;
		}
		public void setHQ_MFR_CODE(String hQ_MFR_CODE) {
			HQ_MFR_CODE = hQ_MFR_CODE;
		}
		public int getHQ_NDAYS_NWEEKSALES() {
			return HQ_NDAYS_NWEEKSALES;
		}
		public void setHQ_NDAYS_NWEEKSALES(int hQ_NDAYS_NWEEKSALES) {
			HQ_NDAYS_NWEEKSALES = hQ_NDAYS_NWEEKSALES;
		}
		public int getHQ_PERC_NWEEK_SALES() {
			return HQ_PERC_NWEEK_SALES;
		}
		public void setHQ_PERC_NWEEK_SALES(int hQ_PERC_NWEEK_SALES) {
			HQ_PERC_NWEEK_SALES = hQ_PERC_NWEEK_SALES;
		}
		public int getIS_INTEGRATION() {
			return IS_INTEGRATION;
		}
		public void setIS_INTEGRATION(int iS_INTEGRATION) {
			IS_INTEGRATION = iS_INTEGRATION;
		}
		public String getITEM_INCLUSIVETAX() {
			return ITEM_INCLUSIVETAX;
		}
		public void setITEM_INCLUSIVETAX(String iTEM_INCLUSIVETAX) {
			ITEM_INCLUSIVETAX = iTEM_INCLUSIVETAX;
		}
		public double getITEM_ITEM_PER_UNIT() {
			return ITEM_ITEM_PER_UNIT;
		}
		public void setITEM_ITEM_PER_UNIT(double iTEM_ITEM_PER_UNIT) {
			ITEM_ITEM_PER_UNIT = iTEM_ITEM_PER_UNIT;
		}
		public int getITEM_MAX_STOCK() {
			return ITEM_MAX_STOCK;
		}
		public void setITEM_MAX_STOCK(int iTEM_MAX_STOCK) {
			ITEM_MAX_STOCK = iTEM_MAX_STOCK;
		}
		public int getITEM_MIN_STOCK() {
			return ITEM_MIN_STOCK;
		}
		public void setITEM_MIN_STOCK(int iTEM_MIN_STOCK) {
			ITEM_MIN_STOCK = iTEM_MIN_STOCK;
		}
		public String getITEM_NAME() {
			return ITEM_NAME;
		}
		public void setITEM_NAME(String iTEM_NAME) {
			ITEM_NAME = iTEM_NAME;
		}
		public double getITEM_REPACK_CONVERTION() {
			return ITEM_REPACK_CONVERTION;
		}
		public void setITEM_REPACK_CONVERTION(double iTEM_REPACK_CONVERTION) {
			ITEM_REPACK_CONVERTION = iTEM_REPACK_CONVERTION;
		}
		public String getMAIN_DIST_CODE() {
			return MAIN_DIST_CODE;
		}
		public void setMAIN_DIST_CODE(String mAIN_DIST_CODE) {
			MAIN_DIST_CODE = mAIN_DIST_CODE;
		}
		public String getMIH_ALLOWNEGSTOCK() {
			return MIH_ALLOWNEGSTOCK;
		}
		public void setMIH_ALLOWNEGSTOCK(String mIH_ALLOWNEGSTOCK) {
			MIH_ALLOWNEGSTOCK = mIH_ALLOWNEGSTOCK;
		}
		public String getMIH_ALLOWRATEEDIT() {
			return MIH_ALLOWRATEEDIT;
		}
		public void setMIH_ALLOWRATEEDIT(String mIH_ALLOWRATEEDIT) {
			MIH_ALLOWRATEEDIT = mIH_ALLOWRATEEDIT;
		}
		public int getMIH_ALLOW_CANCEL() {
			return MIH_ALLOW_CANCEL;
		}
		public void setMIH_ALLOW_CANCEL(int mIH_ALLOW_CANCEL) {
			MIH_ALLOW_CANCEL = mIH_ALLOW_CANCEL;
		}
		public int getMIH_ALLOW_PRICE() {
			return MIH_ALLOW_PRICE;
		}
		public void setMIH_ALLOW_PRICE(int mIH_ALLOW_PRICE) {
			MIH_ALLOW_PRICE = mIH_ALLOW_PRICE;
		}
		public String getMIH_ALLOW_WASTAGE() {
			return MIH_ALLOW_WASTAGE;
		}
		public void setMIH_ALLOW_WASTAGE(String mIH_ALLOW_WASTAGE) {
			MIH_ALLOW_WASTAGE = mIH_ALLOW_WASTAGE;
		}
		public int getMIH_APPLIES_ONLINE() {
			return MIH_APPLIES_ONLINE;
		}
		public void setMIH_APPLIES_ONLINE(int mIH_APPLIES_ONLINE) {
			MIH_APPLIES_ONLINE = mIH_APPLIES_ONLINE;
		}
		public double getMIH_AVG_DAY_SALES() {
			return MIH_AVG_DAY_SALES;
		}
		public void setMIH_AVG_DAY_SALES(double mIH_AVG_DAY_SALES) {
			MIH_AVG_DAY_SALES = mIH_AVG_DAY_SALES;
		}
		public int getMIH_BATCH_SELECT() {
			return MIH_BATCH_SELECT;
		}
		public void setMIH_BATCH_SELECT(int mIH_BATCH_SELECT) {
			MIH_BATCH_SELECT = mIH_BATCH_SELECT;
		}
		public int getMIH_BLOCK_UNIQUEBARCODE() {
			return MIH_BLOCK_UNIQUEBARCODE;
		}
		public void setMIH_BLOCK_UNIQUEBARCODE(int mIH_BLOCK_UNIQUEBARCODE) {
			MIH_BLOCK_UNIQUEBARCODE = mIH_BLOCK_UNIQUEBARCODE;
		}
		public double getMIH_BUFFER_DAYS() {
			return MIH_BUFFER_DAYS;
		}
		public void setMIH_BUFFER_DAYS(double mIH_BUFFER_DAYS) {
			MIH_BUFFER_DAYS = mIH_BUFFER_DAYS;
		}
		public int getMIH_DISPLAY_ORDER() {
			return MIH_DISPLAY_ORDER;
		}
		public void setMIH_DISPLAY_ORDER(int mIH_DISPLAY_ORDER) {
			MIH_DISPLAY_ORDER = mIH_DISPLAY_ORDER;
		}
		public int getMIH_DYNAMIC_COMBO() {
			return MIH_DYNAMIC_COMBO;
		}
		public void setMIH_DYNAMIC_COMBO(int mIH_DYNAMIC_COMBO) {
			MIH_DYNAMIC_COMBO = mIH_DYNAMIC_COMBO;
		}
		public double getMIH_EXTRACESS_PER_QTY() {
			return MIH_EXTRACESS_PER_QTY;
		}
		public void setMIH_EXTRACESS_PER_QTY(double mIH_EXTRACESS_PER_QTY) {
			MIH_EXTRACESS_PER_QTY = mIH_EXTRACESS_PER_QTY;
		}
		public double getMIH_GATE_KEEP_MARGIN_ON_MRP() {
			return MIH_GATE_KEEP_MARGIN_ON_MRP;
		}
		public void setMIH_GATE_KEEP_MARGIN_ON_MRP(double mIH_GATE_KEEP_MARGIN_ON_MRP) {
			MIH_GATE_KEEP_MARGIN_ON_MRP = mIH_GATE_KEEP_MARGIN_ON_MRP;
		}
		public int getMIH_GST_PRODTYPE() {
			return MIH_GST_PRODTYPE;
		}
		public void setMIH_GST_PRODTYPE(int mIH_GST_PRODTYPE) {
			MIH_GST_PRODTYPE = mIH_GST_PRODTYPE;
		}
		public int getMIH_INDENT_EXPHRS() {
			return MIH_INDENT_EXPHRS;
		}
		public void setMIH_INDENT_EXPHRS(int mIH_INDENT_EXPHRS) {
			MIH_INDENT_EXPHRS = mIH_INDENT_EXPHRS;
		}
		public String getMIH_ISSCHEME() {
			return MIH_ISSCHEME;
		}
		public void setMIH_ISSCHEME(String mIH_ISSCHEME) {
			MIH_ISSCHEME = mIH_ISSCHEME;
		}
		public int getMIH_ITEMDISC_TYPE() {
			return MIH_ITEMDISC_TYPE;
		}
		public void setMIH_ITEMDISC_TYPE(int mIH_ITEMDISC_TYPE) {
			MIH_ITEMDISC_TYPE = mIH_ITEMDISC_TYPE;
		}
		public String getMIH_ITEM_BOX() {
			return MIH_ITEM_BOX;
		}
		public void setMIH_ITEM_BOX(String mIH_ITEM_BOX) {
			MIH_ITEM_BOX = mIH_ITEM_BOX;
		}
		public double getMIH_ITEM_DISC() {
			return MIH_ITEM_DISC;
		}
		public void setMIH_ITEM_DISC(double mIH_ITEM_DISC) {
			MIH_ITEM_DISC = mIH_ITEM_DISC;
		}
		public int getMIH_ITEM_MAX_DAYS() {
			return MIH_ITEM_MAX_DAYS;
		}
		public void setMIH_ITEM_MAX_DAYS(int mIH_ITEM_MAX_DAYS) {
			MIH_ITEM_MAX_DAYS = mIH_ITEM_MAX_DAYS;
		}
		public double getMIH_ITEM_MAX_VAL() {
			return MIH_ITEM_MAX_VAL;
		}
		public void setMIH_ITEM_MAX_VAL(double mIH_ITEM_MAX_VAL) {
			MIH_ITEM_MAX_VAL = mIH_ITEM_MAX_VAL;
		}
		public int getMIH_ITEM_MIN_DAYS() {
			return MIH_ITEM_MIN_DAYS;
		}
		public void setMIH_ITEM_MIN_DAYS(int mIH_ITEM_MIN_DAYS) {
			MIH_ITEM_MIN_DAYS = mIH_ITEM_MIN_DAYS;
		}
		public double getMIH_ITEM_MIN_VAL() {
			return MIH_ITEM_MIN_VAL;
		}
		public void setMIH_ITEM_MIN_VAL(double mIH_ITEM_MIN_VAL) {
			MIH_ITEM_MIN_VAL = mIH_ITEM_MIN_VAL;
		}
		public String getMIH_ITEM_RACK() {
			return MIH_ITEM_RACK;
		}
		public void setMIH_ITEM_RACK(String mIH_ITEM_RACK) {
			MIH_ITEM_RACK = mIH_ITEM_RACK;
		}
		public String getMIH_ITEM_SHELF() {
			return MIH_ITEM_SHELF;
		}
		public void setMIH_ITEM_SHELF(String mIH_ITEM_SHELF) {
			MIH_ITEM_SHELF = mIH_ITEM_SHELF;
		}
		public int getMIH_LEAD_TIME() {
			return MIH_LEAD_TIME;
		}
		public void setMIH_LEAD_TIME(int mIH_LEAD_TIME) {
			MIH_LEAD_TIME = mIH_LEAD_TIME;
		}
		public String getMIH_LOOSE_SALE_ALLOWED() {
			return MIH_LOOSE_SALE_ALLOWED;
		}
		public void setMIH_LOOSE_SALE_ALLOWED(String mIH_LOOSE_SALE_ALLOWED) {
			MIH_LOOSE_SALE_ALLOWED = mIH_LOOSE_SALE_ALLOWED;
		}
		public int getMIH_MAX_BILL_QTY() {
			return MIH_MAX_BILL_QTY;
		}
		public void setMIH_MAX_BILL_QTY(int mIH_MAX_BILL_QTY) {
			MIH_MAX_BILL_QTY = mIH_MAX_BILL_QTY;
		}
		public double getMIH_MAX_ITEM_DISC_PERC() {
			return MIH_MAX_ITEM_DISC_PERC;
		}
		public void setMIH_MAX_ITEM_DISC_PERC(double mIH_MAX_ITEM_DISC_PERC) {
			MIH_MAX_ITEM_DISC_PERC = mIH_MAX_ITEM_DISC_PERC;
		}
		public double getMIH_MAX_RATE() {
			return MIH_MAX_RATE;
		}
		public void setMIH_MAX_RATE(double mIH_MAX_RATE) {
			MIH_MAX_RATE = mIH_MAX_RATE;
		}
		public int getMIH_MAX_SALES_ORDER_QTY() {
			return MIH_MAX_SALES_ORDER_QTY;
		}
		public void setMIH_MAX_SALES_ORDER_QTY(int mIH_MAX_SALES_ORDER_QTY) {
			MIH_MAX_SALES_ORDER_QTY = mIH_MAX_SALES_ORDER_QTY;
		}
		public double getMIH_MINBILLQTY() {
			return MIH_MINBILLQTY;
		}
		public void setMIH_MINBILLQTY(double mIH_MINBILLQTY) {
			MIH_MINBILLQTY = mIH_MINBILLQTY;
		}
		public int getMIH_MIN_SALES_ORDER_QTY() {
			return MIH_MIN_SALES_ORDER_QTY;
		}
		public void setMIH_MIN_SALES_ORDER_QTY(int mIH_MIN_SALES_ORDER_QTY) {
			MIH_MIN_SALES_ORDER_QTY = mIH_MIN_SALES_ORDER_QTY;
		}
		public int getMIH_MIN_SALE_DAYS_REQ() {
			return MIH_MIN_SALE_DAYS_REQ;
		}
		public void setMIH_MIN_SALE_DAYS_REQ(int mIH_MIN_SALE_DAYS_REQ) {
			MIH_MIN_SALE_DAYS_REQ = mIH_MIN_SALE_DAYS_REQ;
		}
		public int getMIH_MIN_SHELF_LIFE() {
			return MIH_MIN_SHELF_LIFE;
		}
		public void setMIH_MIN_SHELF_LIFE(int mIH_MIN_SHELF_LIFE) {
			MIH_MIN_SHELF_LIFE = mIH_MIN_SHELF_LIFE;
		}
		public int getMIH_MIN_SHELF_LIFE_PERC() {
			return MIH_MIN_SHELF_LIFE_PERC;
		}
		public void setMIH_MIN_SHELF_LIFE_PERC(int mIH_MIN_SHELF_LIFE_PERC) {
			MIH_MIN_SHELF_LIFE_PERC = mIH_MIN_SHELF_LIFE_PERC;
		}
		public double getMIH_MRP() {
			return MIH_MRP;
		}
		public void setMIH_MRP(double mIH_MRP) {
			MIH_MRP = mIH_MRP;
		}
		public double getMIH_NOT_VALIDATE_COST() {
			return MIH_NOT_VALIDATE_COST;
		}
		public void setMIH_NOT_VALIDATE_COST(double mIH_NOT_VALIDATE_COST) {
			MIH_NOT_VALIDATE_COST = mIH_NOT_VALIDATE_COST;
		}
		public double getMIH_ONLINE_SPL_PRICE() {
			return MIH_ONLINE_SPL_PRICE;
		}
		public void setMIH_ONLINE_SPL_PRICE(double mIH_ONLINE_SPL_PRICE) {
			MIH_ONLINE_SPL_PRICE = mIH_ONLINE_SPL_PRICE;
		}
		public String getMIH_PURCHASE() {
			return MIH_PURCHASE;
		}
		public void setMIH_PURCHASE(String mIH_PURCHASE) {
			MIH_PURCHASE = mIH_PURCHASE;
		}
		public double getMIH_PUR_PRICE() {
			return MIH_PUR_PRICE;
		}
		public void setMIH_PUR_PRICE(double mIH_PUR_PRICE) {
			MIH_PUR_PRICE = mIH_PUR_PRICE;
		}
		public double getMIH_PUR_RATE() {
			return MIH_PUR_RATE;
		}
		public void setMIH_PUR_RATE(double mIH_PUR_RATE) {
			MIH_PUR_RATE = mIH_PUR_RATE;
		}
		public int getMIH_QTYNOTEDITABLE() {
			return MIH_QTYNOTEDITABLE;
		}
		public void setMIH_QTYNOTEDITABLE(int mIH_QTYNOTEDITABLE) {
			MIH_QTYNOTEDITABLE = mIH_QTYNOTEDITABLE;
		}
		public int getMIH_REORDER_FORMULA() {
			return MIH_REORDER_FORMULA;
		}
		public void setMIH_REORDER_FORMULA(int mIH_REORDER_FORMULA) {
			MIH_REORDER_FORMULA = mIH_REORDER_FORMULA;
		}
		public int getMIH_REORDER_TYPE() {
			return MIH_REORDER_TYPE;
		}
		public void setMIH_REORDER_TYPE(int mIH_REORDER_TYPE) {
			MIH_REORDER_TYPE = mIH_REORDER_TYPE;
		}
		public int getMIH_REPL_TIME() {
			return MIH_REPL_TIME;
		}
		public void setMIH_REPL_TIME(int mIH_REPL_TIME) {
			MIH_REPL_TIME = mIH_REPL_TIME;
		}
		public int getMIH_RETURN_PERIOD() {
			return MIH_RETURN_PERIOD;
		}
		public void setMIH_RETURN_PERIOD(int mIH_RETURN_PERIOD) {
			MIH_RETURN_PERIOD = mIH_RETURN_PERIOD;
		}
		public int getMIH_RET_DAYS() {
			return MIH_RET_DAYS;
		}
		public void setMIH_RET_DAYS(int mIH_RET_DAYS) {
			MIH_RET_DAYS = mIH_RET_DAYS;
		}
		public String getMIH_SALES() {
			return MIH_SALES;
		}
		public void setMIH_SALES(String mIH_SALES) {
			MIH_SALES = mIH_SALES;
		}
		public double getMIH_SHELF_FIT() {
			return MIH_SHELF_FIT;
		}
		public void setMIH_SHELF_FIT(double mIH_SHELF_FIT) {
			MIH_SHELF_FIT = mIH_SHELF_FIT;
		}
		public int getMIH_SINGLE_SELLING() {
			return MIH_SINGLE_SELLING;
		}
		public void setMIH_SINGLE_SELLING(int mIH_SINGLE_SELLING) {
			MIH_SINGLE_SELLING = mIH_SINGLE_SELLING;
		}
		public double getMIH_SPL_RATE() {
			return MIH_SPL_RATE;
		}
		public void setMIH_SPL_RATE(double mIH_SPL_RATE) {
			MIH_SPL_RATE = mIH_SPL_RATE;
		}
		public int getMIH_STO_NOTALLOW() {
			return MIH_STO_NOTALLOW;
		}
		public void setMIH_STO_NOTALLOW(int mIH_STO_NOTALLOW) {
			MIH_STO_NOTALLOW = mIH_STO_NOTALLOW;
		}
		public int getMIH_SYS_BATCH() {
			return MIH_SYS_BATCH;
		}
		public void setMIH_SYS_BATCH(int mIH_SYS_BATCH) {
			MIH_SYS_BATCH = mIH_SYS_BATCH;
		}
		public String getMIH_TAX_TYPE() {
			return MIH_TAX_TYPE;
		}
		public void setMIH_TAX_TYPE(String mIH_TAX_TYPE) {
			MIH_TAX_TYPE = mIH_TAX_TYPE;
		}
		public double getMIH_TOLE_LMT() {
			return MIH_TOLE_LMT;
		}
		public void setMIH_TOLE_LMT(double mIH_TOLE_LMT) {
			MIH_TOLE_LMT = mIH_TOLE_LMT;
		}
		public int getMIH_WARRANTY_MONTHS() {
			return MIH_WARRANTY_MONTHS;
		}
		public void setMIH_WARRANTY_MONTHS(int mIH_WARRANTY_MONTHS) {
			MIH_WARRANTY_MONTHS = mIH_WARRANTY_MONTHS;
		}
		public String getOS_BLOCK_OUTLET_PUR() {
			return OS_BLOCK_OUTLET_PUR;
		}
		public void setOS_BLOCK_OUTLET_PUR(String oS_BLOCK_OUTLET_PUR) {
			OS_BLOCK_OUTLET_PUR = oS_BLOCK_OUTLET_PUR;
		}
		public int getPACKING_STAGE() {
			return PACKING_STAGE;
		}
		public void setPACKING_STAGE(int pACKING_STAGE) {
			PACKING_STAGE = pACKING_STAGE;
		}
		public double getREORDER_QTY() {
			return REORDER_QTY;
		}
		public void setREORDER_QTY(double rEORDER_QTY) {
			REORDER_QTY = rEORDER_QTY;
		}
		public String getSHELF_LIFE() {
			return SHELF_LIFE;
		}
		public void setSHELF_LIFE(String sHELF_LIFE) {
			SHELF_LIFE = sHELF_LIFE;
		}
		public String getTRADE_CONF() {
			return TRADE_CONF;
		}
		public void setTRADE_CONF(String tRADE_CONF) {
			TRADE_CONF = tRADE_CONF;
		}
		public double getWEIGHT_PER_UNIT() {
			return WEIGHT_PER_UNIT;
		}
		public void setWEIGHT_PER_UNIT(double wEIGHT_PER_UNIT) {
			WEIGHT_PER_UNIT = wEIGHT_PER_UNIT;
		}
		public String getMIH_GST_UOM() {
			return MIH_GST_UOM;
		}
		public void setMIH_GST_UOM(String mIH_GST_UOM) {
			MIH_GST_UOM = mIH_GST_UOM;
		}
		public int getMIH_GST_CODE() {
			return MIH_GST_CODE;
		}
		public void setMIH_GST_CODE(int mIH_GST_CODE) {
			MIH_GST_CODE = mIH_GST_CODE;
		}
		public String getMIH_UOM_TYPE() {
			return MIH_UOM_TYPE;
		}
		public void setMIH_UOM_TYPE(String mIH_UOM_TYPE) {
			MIH_UOM_TYPE = mIH_UOM_TYPE;
		}
		public String getMIH_UOM_SUB() {
			return MIH_UOM_SUB;
		}
		public void setMIH_UOM_SUB(String mIH_UOM_SUB) {
			MIH_UOM_SUB = mIH_UOM_SUB;
		}
		public int getMIH_GST_SLAB() {
			return MIH_GST_SLAB;
		}
		public void setMIH_GST_SLAB(int mIH_GST_SLAB) {
			MIH_GST_SLAB = mIH_GST_SLAB;
		}
		public int getPROD_CAT_ID() {
			return PROD_CAT_ID;
		}
		public void setPROD_CAT_ID(int pROD_CAT_ID) {
			PROD_CAT_ID = pROD_CAT_ID;
		}
		public int getHQ_PUR_TAX_CODE() {
			return HQ_PUR_TAX_CODE;
		}
		public void setHQ_PUR_TAX_CODE(int hQ_PUR_TAX_CODE) {
			HQ_PUR_TAX_CODE = hQ_PUR_TAX_CODE;
		}
		public int getHQ_TAX_CODE() {
			return HQ_TAX_CODE;
		}
		public void setHQ_TAX_CODE(int hQ_TAX_CODE) {
			HQ_TAX_CODE = hQ_TAX_CODE;
		}
		public double getDECIMAL_POINT() {
			return DECIMAL_POINT;
		}
		public void setDECIMAL_POINT(double dECIMAL_POINT) {
			DECIMAL_POINT = dECIMAL_POINT;
		}
		public double getMIH_TEMP_UOM() {
			return MIH_TEMP_UOM;
		}
		public void setMIH_TEMP_UOM(double mIH_TEMP_UOM) {
			MIH_TEMP_UOM = mIH_TEMP_UOM;
		}
		public double getMIH_LENGTH() {
			return MIH_LENGTH;
		}
		public void setMIH_LENGTH(double mIH_LENGTH) {
			MIH_LENGTH = mIH_LENGTH;
		}
		public double getMIH_HEIGHT() {
			return MIH_HEIGHT;
		}
		public void setMIH_HEIGHT(double mIH_HEIGHT) {
			MIH_HEIGHT = mIH_HEIGHT;
		}
		public double getMIH_BREADTH() {
			return MIH_BREADTH;
		}
		public void setMIH_BREADTH(double mIH_BREADTH) {
			MIH_BREADTH = mIH_BREADTH;
		}
		public double getMIH_DEFA_METER() {
			return MIH_DEFA_METER;
		}
		public void setMIH_DEFA_METER(double mIH_DEFA_METER) {
			MIH_DEFA_METER = mIH_DEFA_METER;
		}
		public double getMIH_PURC_NET() {
			return MIH_PURC_NET;
		}
		public void setMIH_PURC_NET(double mIH_PURC_NET) {
			MIH_PURC_NET = mIH_PURC_NET;
		}
		public double getMIH_REMAIN_QTY() {
			return MIH_REMAIN_QTY;
		}
		public void setMIH_REMAIN_QTY(double mIH_REMAIN_QTY) {
			MIH_REMAIN_QTY = mIH_REMAIN_QTY;
		}
		public double getMIH_PURCHASE_DISC_PERC() {
			return MIH_PURCHASE_DISC_PERC;
		}
		public void setMIH_PURCHASE_DISC_PERC(double mIH_PURCHASE_DISC_PERC) {
			MIH_PURCHASE_DISC_PERC = mIH_PURCHASE_DISC_PERC;
		}
		public double getMIH_ALLOW_CONVERSION() {
			return MIH_ALLOW_CONVERSION;
		}
		public void setMIH_ALLOW_CONVERSION(double mIH_ALLOW_CONVERSION) {
			MIH_ALLOW_CONVERSION = mIH_ALLOW_CONVERSION;
		}
		public double getMIH_VALIDMRP() {
			return MIH_VALIDMRP;
		}
		public void setMIH_VALIDMRP(double mIH_VALIDMRP) {
			MIH_VALIDMRP = mIH_VALIDMRP;
		}
		public double getMIH_SLSRETURN() {
			return MIH_SLSRETURN;
		}
		public void setMIH_SLSRETURN(double mIH_SLSRETURN) {
			MIH_SLSRETURN = mIH_SLSRETURN;
		}
		public double getMIH_EXCHANGE() {
			return MIH_EXCHANGE;
		}
		public void setMIH_EXCHANGE(double mIH_EXCHANGE) {
			MIH_EXCHANGE = mIH_EXCHANGE;
		}
		public double getMIH_LOYALTY_ALLOWED() {
			return MIH_LOYALTY_ALLOWED;
		}
		public void setMIH_LOYALTY_ALLOWED(double mIH_LOYALTY_ALLOWED) {
			MIH_LOYALTY_ALLOWED = mIH_LOYALTY_ALLOWED;
		}
		public double getMIH_SNO_REQUIRED() {
			return MIH_SNO_REQUIRED;
		}
		public void setMIH_SNO_REQUIRED(double mIH_SNO_REQUIRED) {
			MIH_SNO_REQUIRED = mIH_SNO_REQUIRED;
		}
		public double getMIH_SEND_WEIGHT() {
			return MIH_SEND_WEIGHT;
		}
		public void setMIH_SEND_WEIGHT(double mIH_SEND_WEIGHT) {
			MIH_SEND_WEIGHT = mIH_SEND_WEIGHT;
		}
		public double getMIH_ALLOW_COUPONTENDER() {
			return MIH_ALLOW_COUPONTENDER;
		}
		public void setMIH_ALLOW_COUPONTENDER(double mIH_ALLOW_COUPONTENDER) {
			MIH_ALLOW_COUPONTENDER = mIH_ALLOW_COUPONTENDER;
		}
		public double getMIH_PUR_CALC_GST_ON() {
			return MIH_PUR_CALC_GST_ON;
		}
		public void setMIH_PUR_CALC_GST_ON(double mIH_PUR_CALC_GST_ON) {
			MIH_PUR_CALC_GST_ON = mIH_PUR_CALC_GST_ON;
		}
		public double getMIH_ALLOW_LESS_LCOST() {
			return MIH_ALLOW_LESS_LCOST;
		}
		public void setMIH_ALLOW_LESS_LCOST(double mIH_ALLOW_LESS_LCOST) {
			MIH_ALLOW_LESS_LCOST = mIH_ALLOW_LESS_LCOST;
		}
		public double getMIH_ADDON_PRICE() {
			return MIH_ADDON_PRICE;
		}
		public void setMIH_ADDON_PRICE(double mIH_ADDON_PRICE) {
			MIH_ADDON_PRICE = mIH_ADDON_PRICE;
		}
		public double getMIH_SERVICEABLE() {
			return MIH_SERVICEABLE;
		}
		public void setMIH_SERVICEABLE(double mIH_SERVICEABLE) {
			MIH_SERVICEABLE = mIH_SERVICEABLE;
		}
		public double getMIH_ALLOW_ITEM_FREE() {
			return MIH_ALLOW_ITEM_FREE;
		}
		public void setMIH_ALLOW_ITEM_FREE(double mIH_ALLOW_ITEM_FREE) {
			MIH_ALLOW_ITEM_FREE = mIH_ALLOW_ITEM_FREE;
		}
		public double getMIH_WEIGHT_SALE_TYPE() {
			return MIH_WEIGHT_SALE_TYPE;
		}
		public void setMIH_WEIGHT_SALE_TYPE(double mIH_WEIGHT_SALE_TYPE) {
			MIH_WEIGHT_SALE_TYPE = mIH_WEIGHT_SALE_TYPE;
		}
		public double getMIH_RATE_CONF() {
			return MIH_RATE_CONF;
		}
		public void setMIH_RATE_CONF(double mIH_RATE_CONF) {
			MIH_RATE_CONF = mIH_RATE_CONF;
		}
		public double getMIH_BARCODE_APPLY() {
			return MIH_BARCODE_APPLY;
		}
		public void setMIH_BARCODE_APPLY(double mIH_BARCODE_APPLY) {
			MIH_BARCODE_APPLY = mIH_BARCODE_APPLY;
		}
		public double getMIH_BARCODE_PRINT() {
			return MIH_BARCODE_PRINT;
		}
		public void setMIH_BARCODE_PRINT(double mIH_BARCODE_PRINT) {
			MIH_BARCODE_PRINT = mIH_BARCODE_PRINT;
		}
		public double getMIH_GATE_KEEP_MARGIN() {
			return MIH_GATE_KEEP_MARGIN;
		}
		public void setMIH_GATE_KEEP_MARGIN(double mIH_GATE_KEEP_MARGIN) {
			MIH_GATE_KEEP_MARGIN = mIH_GATE_KEEP_MARGIN;
		}
		public double getMIH_POEXCESS_PERC() {
			return MIH_POEXCESS_PERC;
		}
		public void setMIH_POEXCESS_PERC(double mIH_POEXCESS_PERC) {
			MIH_POEXCESS_PERC = mIH_POEXCESS_PERC;
		}
		public double getMIH_SOEXCESS_PERC() {
			return MIH_SOEXCESS_PERC;
		}
		public void setMIH_SOEXCESS_PERC(double mIH_SOEXCESS_PERC) {
			MIH_SOEXCESS_PERC = mIH_SOEXCESS_PERC;
		}
		public double getMIH_INDENT_TYPE() {
			return MIH_INDENT_TYPE;
		}
		public void setMIH_INDENT_TYPE(double mIH_INDENT_TYPE) {
			MIH_INDENT_TYPE = mIH_INDENT_TYPE;
		}
		public double getMIH_DELIVERY_TYPE() {
			return MIH_DELIVERY_TYPE;
		}
		public void setMIH_DELIVERY_TYPE(double mIH_DELIVERY_TYPE) {
			MIH_DELIVERY_TYPE = mIH_DELIVERY_TYPE;
		}
		public double getMIH_PRICE_POLICY() {
			return MIH_PRICE_POLICY;
		}
		public void setMIH_PRICE_POLICY(double mIH_PRICE_POLICY) {
			MIH_PRICE_POLICY = mIH_PRICE_POLICY;
		}
		public double getMIH_TAX_CALC_ON() {
			return MIH_TAX_CALC_ON;
		}
		public void setMIH_TAX_CALC_ON(double mIH_TAX_CALC_ON) {
			MIH_TAX_CALC_ON = mIH_TAX_CALC_ON;
		}
		public double getMIH_DAILY_PHY_AUDIT() {
			return MIH_DAILY_PHY_AUDIT;
		}
		public void setMIH_DAILY_PHY_AUDIT(double mIH_DAILY_PHY_AUDIT) {
			MIH_DAILY_PHY_AUDIT = mIH_DAILY_PHY_AUDIT;
		}
		public double getMIH_UOM_CONVERTION() {
			return MIH_UOM_CONVERTION;
		}
		public void setMIH_UOM_CONVERTION(double mIH_UOM_CONVERTION) {
			MIH_UOM_CONVERTION = mIH_UOM_CONVERTION;
		}
		public double getMIH_FAVOURITE() {
			return MIH_FAVOURITE;
		}
		public void setMIH_FAVOURITE(double mIH_FAVOURITE) {
			MIH_FAVOURITE = mIH_FAVOURITE;
		}
		public double getMIH_VEG() {
			return MIH_VEG;
		}
		public void setMIH_VEG(double mIH_VEG) {
			MIH_VEG = mIH_VEG;
		}
		public double getMIH_TOUT() {
			return MIH_TOUT;
		}
		public void setMIH_TOUT(double mIH_TOUT) {
			MIH_TOUT = mIH_TOUT;
		}
		public double getMIH_ITEM_SELECTION() {
			return MIH_ITEM_SELECTION;
		}
		public void setMIH_ITEM_SELECTION(double mIH_ITEM_SELECTION) {
			MIH_ITEM_SELECTION = mIH_ITEM_SELECTION;
		}
		public double getMIH_STK_TRANSFER() {
			return MIH_STK_TRANSFER;
		}
		public void setMIH_STK_TRANSFER(double mIH_STK_TRANSFER) {
			MIH_STK_TRANSFER = mIH_STK_TRANSFER;
		}
		public double getCOMMODITY_CODE() {
			return COMMODITY_CODE;
		}
		public void setCOMMODITY_CODE(double cOMMODITY_CODE) {
			COMMODITY_CODE = cOMMODITY_CODE;
		}
		private double GRIND_PER;
        private int HQ_ITEM_CODE;
        private String HQ_MFR_CODE;
        private int HQ_NDAYS_NWEEKSALES;
        private int HQ_PERC_NWEEK_SALES;
        private int IS_INTEGRATION;
        private String ITEM_INCLUSIVETAX;
        private double ITEM_ITEM_PER_UNIT;
        private int ITEM_MAX_STOCK;
        private int ITEM_MIN_STOCK;
        private String ITEM_NAME;
        private double ITEM_REPACK_CONVERTION;
        private String MAIN_DIST_CODE;
        private String MIH_ALLOWNEGSTOCK;
        private String MIH_ALLOWRATEEDIT;
        private int MIH_ALLOW_CANCEL;
        private int MIH_ALLOW_PRICE;
        private String MIH_ALLOW_WASTAGE;
        private int MIH_APPLIES_ONLINE;
        private double MIH_AVG_DAY_SALES;
        private int MIH_BATCH_SELECT;
        private int MIH_BLOCK_UNIQUEBARCODE;
        private double MIH_BUFFER_DAYS;
        private int MIH_DISPLAY_ORDER;
        private int MIH_DYNAMIC_COMBO;
        private double MIH_EXTRACESS_PER_QTY;
        private double MIH_GATE_KEEP_MARGIN_ON_MRP;
        private int MIH_GST_PRODTYPE;
        private int MIH_INDENT_EXPHRS;
        private String MIH_ISSCHEME;
        private int MIH_ITEMDISC_TYPE;
        private String MIH_ITEM_BOX;
        private double MIH_ITEM_DISC;
        private int MIH_ITEM_MAX_DAYS;
        private double MIH_ITEM_MAX_VAL;
        private int MIH_ITEM_MIN_DAYS;
        private double MIH_ITEM_MIN_VAL;
        private String MIH_ITEM_RACK;
        private String MIH_ITEM_SHELF;
        private int MIH_LEAD_TIME;
        private String MIH_LOOSE_SALE_ALLOWED;
        private int MIH_MAX_BILL_QTY;
        private double MIH_MAX_ITEM_DISC_PERC;
        private double MIH_MAX_RATE;
        private int MIH_MAX_SALES_ORDER_QTY;
        private double MIH_MINBILLQTY;
        private int MIH_MIN_SALES_ORDER_QTY;
        private int MIH_MIN_SALE_DAYS_REQ;
        private int MIH_MIN_SHELF_LIFE;
        private int MIH_MIN_SHELF_LIFE_PERC;
        private double MIH_MRP;
        private double MIH_NOT_VALIDATE_COST;
        private double MIH_ONLINE_SPL_PRICE;
        private String MIH_PURCHASE;
        private double MIH_PUR_PRICE;
        private double MIH_PUR_RATE;
        private int MIH_QTYNOTEDITABLE;
        private int MIH_REORDER_FORMULA;
        private int MIH_REORDER_TYPE;
        private int MIH_REPL_TIME;
        private int MIH_RETURN_PERIOD;
        private int MIH_RET_DAYS;
        private String MIH_SALES;
        private double MIH_SHELF_FIT;
        private int MIH_SINGLE_SELLING;
        private double MIH_SPL_RATE;
        private int MIH_STO_NOTALLOW;
        private int MIH_SYS_BATCH;
        private String MIH_TAX_TYPE;
        private double MIH_TOLE_LMT;
        private int MIH_WARRANTY_MONTHS;
        private String OS_BLOCK_OUTLET_PUR;
        private int PACKING_STAGE;
        private double REORDER_QTY;
        private String SHELF_LIFE;
        private String TRADE_CONF;
        private double WEIGHT_PER_UNIT;
        private String MIH_GST_UOM;
        private int MIH_GST_CODE;
        private String MIH_UOM_TYPE;
        private String MIH_UOM_SUB;
        private int MIH_GST_SLAB;
        private int PROD_CAT_ID;
        private int HQ_PUR_TAX_CODE;
        private int HQ_TAX_CODE;
        private double DECIMAL_POINT;
        private double MIH_TEMP_UOM;
        private double MIH_LENGTH;
        private double MIH_HEIGHT;
        private double MIH_BREADTH;
        private double MIH_DEFA_METER;
        private double MIH_PURC_NET;
        private double MIH_REMAIN_QTY;
        private double MIH_PURCHASE_DISC_PERC;
        private double MIH_ALLOW_CONVERSION;
        private double MIH_VALIDMRP;
        private double MIH_SLSRETURN;
        private double MIH_EXCHANGE;
        private double MIH_LOYALTY_ALLOWED;
        private double MIH_SNO_REQUIRED;
        private double MIH_SEND_WEIGHT;
        private double MIH_ALLOW_COUPONTENDER;
        private double MIH_PUR_CALC_GST_ON;
        private double MIH_ALLOW_LESS_LCOST;
        private double MIH_ADDON_PRICE;
        private double MIH_SERVICEABLE;
        private double MIH_ALLOW_ITEM_FREE;
        private double MIH_WEIGHT_SALE_TYPE;
        private double MIH_RATE_CONF;
        private double MIH_BARCODE_APPLY;
        private double MIH_BARCODE_PRINT;
        private double MIH_GATE_KEEP_MARGIN;
        private double MIH_POEXCESS_PERC;
        private double MIH_SOEXCESS_PERC;
        private double MIH_INDENT_TYPE;
        private double MIH_DELIVERY_TYPE;
        private double MIH_PRICE_POLICY;
        private double MIH_TAX_CALC_ON;
        private double MIH_DAILY_PHY_AUDIT;
        private double MIH_UOM_CONVERTION;
        private double MIH_FAVOURITE;
        private double MIH_VEG;
        private double MIH_TOUT;
        private double MIH_ITEM_SELECTION;
        private double MIH_STK_TRANSFER;
        private double COMMODITY_CODE;

       
    }
    
    

}
