package com.example.erpnext.model;

import java.math.BigDecimal;
import java.util.Date;
import java.time.LocalTime;

public class Purchase_invoice {
    private String name;
    private Date creation;
    private Date modified;
    private String modifiedBy;
    private String owner;
    private int docstatus;
    private int idx;
    private String title;
    private String namingSeries;
    private String status;
    private String supplier;
    private String supplierName;
    private String taxId;
    private String company;
    private Date postingDate;
    private LocalTime postingTime;
    private boolean setPostingTime;
    private Date dueDate;
    private boolean isPaid;
    private boolean isReturn;
    private String returnAgainst;
    private boolean updateOutstandingForSelf;
    private boolean updateBilledAmountInPurchaseOrder;
    private boolean updateBilledAmountInPurchaseReceipt;
    private boolean applyTds;
    private String taxWithholdingCategory;
    private String amendedFrom;
    private String billNo;
    private Date billDate;
    private String costCenter;
    private String project;
    private String currency;
    private BigDecimal conversionRate;
    private boolean useTransactionDateExchangeRate;
    private String buyingPriceList;
    private String priceListCurrency;
    private BigDecimal plcConversionRate;
    private boolean ignorePricingRule;
    private String scanBarcode;
    private boolean updateStock;
    private String setWarehouse;
    private String setFromWarehouse;
    private boolean isSubcontracted;
    private String rejectedWarehouse;
    private String supplierWarehouse;
    private BigDecimal totalQty;
    private BigDecimal totalNetWeight;
    private BigDecimal grandTotal;
    private BigDecimal paidAmount;
    private BigDecimal outstandingAmount;

    public BigDecimal getOutstandingAmount() {
        return outstandingAmount;
    }
    public void setOutstandingAmount(BigDecimal outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }
    public BigDecimal getPaidAmount() {
        return paidAmount;
    }
    public void setPaidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
    }
    public BigDecimal getGrandTotal() {
        return grandTotal;
    }
    public void setGrandTotal(BigDecimal grandTotal) {
        this.grandTotal = grandTotal;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Date getCreation() {
        return creation;
    }
    public void setCreation(Date creation) {
        this.creation = creation;
    }
    public Date getModified() {
        return modified;
    }
    public void setModified(Date modified) {
        this.modified = modified;
    }
    public String getModifiedBy() {
        return modifiedBy;
    }
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }
    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public int getDocstatus() {
        return docstatus;
    }
    public void setDocstatus(int docstatus) {
        this.docstatus = docstatus;
    }
    public int getIdx() {
        return idx;
    }
    public void setIdx(int idx) {
        this.idx = idx;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getNamingSeries() {
        return namingSeries;
    }
    public void setNamingSeries(String namingSeries) {
        this.namingSeries = namingSeries;
    }
    public String getSupplier() {
        return supplier;
    }
    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
    public String getSupplierName() {
        return supplierName;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
    public String getTaxId() {
        return taxId;
    }
    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    public Date getPostingDate() {
        return postingDate;
    }
    public void setPostingDate(Date postingDate) {
        this.postingDate = postingDate;
    }
    public LocalTime getPostingTime() {
        return postingTime;
    }
    public void setPostingTime(LocalTime postingTime) {
        this.postingTime = postingTime;
    }
    public boolean isSetPostingTime() {
        return setPostingTime;
    }
    public void setSetPostingTime(boolean setPostingTime) {
        this.setPostingTime = setPostingTime;
    }
    public Date getDueDate() {
        return dueDate;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    public boolean isPaid() {
        return isPaid;
    }
    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }
    public boolean isReturn() {
        return isReturn;
    }
    public void setReturn(boolean isReturn) {
        this.isReturn = isReturn;
    }
    public String getReturnAgainst() {
        return returnAgainst;
    }
    public void setReturnAgainst(String returnAgainst) {
        this.returnAgainst = returnAgainst;
    }
    public boolean isUpdateOutstandingForSelf() {
        return updateOutstandingForSelf;
    }
    public void setUpdateOutstandingForSelf(boolean updateOutstandingForSelf) {
        this.updateOutstandingForSelf = updateOutstandingForSelf;
    }
    public boolean isUpdateBilledAmountInPurchaseOrder() {
        return updateBilledAmountInPurchaseOrder;
    }
    public void setUpdateBilledAmountInPurchaseOrder(boolean updateBilledAmountInPurchaseOrder) {
        this.updateBilledAmountInPurchaseOrder = updateBilledAmountInPurchaseOrder;
    }
    public boolean isUpdateBilledAmountInPurchaseReceipt() {
        return updateBilledAmountInPurchaseReceipt;
    }
    public void setUpdateBilledAmountInPurchaseReceipt(boolean updateBilledAmountInPurchaseReceipt) {
        this.updateBilledAmountInPurchaseReceipt = updateBilledAmountInPurchaseReceipt;
    }
    public boolean isApplyTds() {
        return applyTds;
    }
    public void setApplyTds(boolean applyTds) {
        this.applyTds = applyTds;
    }
    public String getTaxWithholdingCategory() {
        return taxWithholdingCategory;
    }
    public void setTaxWithholdingCategory(String taxWithholdingCategory) {
        this.taxWithholdingCategory = taxWithholdingCategory;
    }
    public String getAmendedFrom() {
        return amendedFrom;
    }
    public void setAmendedFrom(String amendedFrom) {
        this.amendedFrom = amendedFrom;
    }
    public String getBillNo() {
        return billNo;
    }
    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }
    public Date getBillDate() {
        return billDate;
    }
    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }
    public String getCostCenter() {
        return costCenter;
    }
    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }
    public String getProject() {
        return project;
    }
    public void setProject(String project) {
        this.project = project;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public BigDecimal getConversionRate() {
        return conversionRate;
    }
    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }
    public boolean isUseTransactionDateExchangeRate() {
        return useTransactionDateExchangeRate;
    }
    public void setUseTransactionDateExchangeRate(boolean useTransactionDateExchangeRate) {
        this.useTransactionDateExchangeRate = useTransactionDateExchangeRate;
    }
    public String getBuyingPriceList() {
        return buyingPriceList;
    }
    public void setBuyingPriceList(String buyingPriceList) {
        this.buyingPriceList = buyingPriceList;
    }
    public String getPriceListCurrency() {
        return priceListCurrency;
    }
    public void setPriceListCurrency(String priceListCurrency) {
        this.priceListCurrency = priceListCurrency;
    }
    public BigDecimal getPlcConversionRate() {
        return plcConversionRate;
    }
    public void setPlcConversionRate(BigDecimal plcConversionRate) {
        this.plcConversionRate = plcConversionRate;
    }
    public boolean isIgnorePricingRule() {
        return ignorePricingRule;
    }
    public void setIgnorePricingRule(boolean ignorePricingRule) {
        this.ignorePricingRule = ignorePricingRule;
    }
    public String getScanBarcode() {
        return scanBarcode;
    }
    public void setScanBarcode(String scanBarcode) {
        this.scanBarcode = scanBarcode;
    }
    public boolean isUpdateStock() {
        return updateStock;
    }
    public void setUpdateStock(boolean updateStock) {
        this.updateStock = updateStock;
    }
    public String getSetWarehouse() {
        return setWarehouse;
    }
    public void setSetWarehouse(String setWarehouse) {
        this.setWarehouse = setWarehouse;
    }
    public String getSetFromWarehouse() {
        return setFromWarehouse;
    }
    public void setSetFromWarehouse(String setFromWarehouse) {
        this.setFromWarehouse = setFromWarehouse;
    }
    public boolean isSubcontracted() {
        return isSubcontracted;
    }
    public void setSubcontracted(boolean isSubcontracted) {
        this.isSubcontracted = isSubcontracted;
    }
    public String getRejectedWarehouse() {
        return rejectedWarehouse;
    }
    public void setRejectedWarehouse(String rejectedWarehouse) {
        this.rejectedWarehouse = rejectedWarehouse;
    }
    public String getSupplierWarehouse() {
        return supplierWarehouse;
    }
    public void setSupplierWarehouse(String supplierWarehouse) {
        this.supplierWarehouse = supplierWarehouse;
    }
    public BigDecimal getTotalQty() {
        return totalQty;
    }
    public void setTotalQty(BigDecimal totalQty) {
        this.totalQty = totalQty;
    }
    public BigDecimal getTotalNetWeight() {
        return totalNetWeight;
    }
    public void setTotalNetWeight(BigDecimal totalNetWeight) {
        this.totalNetWeight = totalNetWeight;
    }
}
