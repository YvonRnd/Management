package com.example.erpnext.model;

import java.math.BigDecimal;
import java.util.Date;

public class Purchase_order {
    private String name;
    private Date creation;
    private Date modified;
    private String modifiedBy;
    private String owner;
    private int docstatus;
    private int idx;
    private String title;
    private String namingSeries;
    private String supplier;
    private String supplierName;
    private String orderConfirmationNo;
    private Date orderConfirmationDate;
    private Date transactionDate;
    private Date scheduleDate;
    private String company;
    private int applyTds;
    private String taxWithholdingCategory;
    private int isSubcontracted;
    private String supplierWarehouse;
    private String amendedFrom;
    private String costCenter;
    private String project;
    private String currency;
    private BigDecimal conversionRate;
    private String buyingPriceList;
    private String priceListCurrency;
    private BigDecimal plcConversionRate;
    private int ignorePricingRule;
    private String scanBarcode;
    private String setFromWarehouse;
    private String setWarehouse;
    private BigDecimal totalQty;
    private BigDecimal totalNetWeight;
    private BigDecimal baseTotal;
    private BigDecimal baseNetTotal;
    private BigDecimal total;
    private BigDecimal netTotal;
    private BigDecimal taxWithholdingNetTotal;
    private BigDecimal baseTaxWithholdingNetTotal;
    private String setReserveWarehouse;
    private String taxCategory;
    private String taxesAndCharges;
    private String shippingRule;
    private String incoterm;
    private String namedPlace;
    private BigDecimal baseTaxesAndChargesAdded;
    private BigDecimal baseTaxesAndChargesDeducted;
    private BigDecimal baseTotalTaxesAndCharges;
    private BigDecimal taxesAndChargesAdded;
    private BigDecimal taxesAndChargesDeducted;
    private BigDecimal totalTaxesAndCharges;
    private BigDecimal baseGrandTotal;
    private BigDecimal baseRoundingAdjustment;
    private String baseInWords;
    private BigDecimal baseRoundedTotal;
    private BigDecimal grandTotal;
    private BigDecimal roundingAdjustment;
    private BigDecimal roundedTotal;
    private int disableRoundedTotal;
    private String inWords;
    private BigDecimal advancePaid;
    private String applyDiscountOn;
    private BigDecimal baseDiscountAmount;
    private BigDecimal additionalDiscountPercentage;
    private BigDecimal discountAmount;
    private String otherChargesCalculation;
    private String supplierAddress;
    private String addressDisplay;
    private String contactPerson;
    private String contactDisplay;
    private String contactMobile;
    private String contactEmail;
    private String shippingAddress;
    private String shippingAddressDisplay;
    private String billingAddress;
    private String billingAddressDisplay;
    private String customer;
    private String customerName;
    private String customerContactPerson;
    private String customerContactDisplay;
    private String customerContactMobile;
    private String customerContactEmail;
    private String paymentTermsTemplate;
    private String tcName;
    private String terms;
    private String status;
    private String advancePaymentStatus;
    private BigDecimal perBilled;
    private BigDecimal perReceived;
    private String letterHead;
    private int groupSameItems;
    private String selectPrintHeading;
    private String language;
    private Date fromDate;
    private Date toDate;
    private String autoRepeat;
    private int isInternalSupplier;
    private String representsCompany;
    private String refSq;
    private String partyAccountCurrency;
    private String interCompanyOrderReference;
    private int isOldSubcontractingFlow;
    private String userTags;
    private String comments;
    private String assign;
    private String likedBy;
    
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
	public String getOrderConfirmationNo() {
		return orderConfirmationNo;
	}
	public void setOrderConfirmationNo(String orderConfirmationNo) {
		this.orderConfirmationNo = orderConfirmationNo;
	}
	public Date getOrderConfirmationDate() {
		return orderConfirmationDate;
	}
	public void setOrderConfirmationDate(Date orderConfirmationDate) {
		this.orderConfirmationDate = orderConfirmationDate;
	}
	public Date getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}
	public Date getScheduleDate() {
		return scheduleDate;
	}
	public void setScheduleDate(Date scheduleDate) {
		this.scheduleDate = scheduleDate;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public int getApplyTds() {
		return applyTds;
	}
	public void setApplyTds(int applyTds) {
		this.applyTds = applyTds;
	}
	public String getTaxWithholdingCategory() {
		return taxWithholdingCategory;
	}
	public void setTaxWithholdingCategory(String taxWithholdingCategory) {
		this.taxWithholdingCategory = taxWithholdingCategory;
	}
	public int getIsSubcontracted() {
		return isSubcontracted;
	}
	public void setIsSubcontracted(int isSubcontracted) {
		this.isSubcontracted = isSubcontracted;
	}
	public String getSupplierWarehouse() {
		return supplierWarehouse;
	}
	public void setSupplierWarehouse(String supplierWarehouse) {
		this.supplierWarehouse = supplierWarehouse;
	}
	public String getAmendedFrom() {
		return amendedFrom;
	}
	public void setAmendedFrom(String amendedFrom) {
		this.amendedFrom = amendedFrom;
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
	public int getIgnorePricingRule() {
		return ignorePricingRule;
	}
	public void setIgnorePricingRule(int ignorePricingRule) {
		this.ignorePricingRule = ignorePricingRule;
	}
	public String getScanBarcode() {
		return scanBarcode;
	}
	public void setScanBarcode(String scanBarcode) {
		this.scanBarcode = scanBarcode;
	}
	public String getSetFromWarehouse() {
		return setFromWarehouse;
	}
	public void setSetFromWarehouse(String setFromWarehouse) {
		this.setFromWarehouse = setFromWarehouse;
	}
	public String getSetWarehouse() {
		return setWarehouse;
	}
	public void setSetWarehouse(String setWarehouse) {
		this.setWarehouse = setWarehouse;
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
	public BigDecimal getBaseTotal() {
		return baseTotal;
	}
	public void setBaseTotal(BigDecimal baseTotal) {
		this.baseTotal = baseTotal;
	}
	public BigDecimal getBaseNetTotal() {
		return baseNetTotal;
	}
	public void setBaseNetTotal(BigDecimal baseNetTotal) {
		this.baseNetTotal = baseNetTotal;
	}
	public BigDecimal getTotal() {
		return total;
	}
	public void setTotal(BigDecimal total) {
		this.total = total;
	}
	public BigDecimal getNetTotal() {
		return netTotal;
	}
	public void setNetTotal(BigDecimal netTotal) {
		this.netTotal = netTotal;
	}
	public BigDecimal getTaxWithholdingNetTotal() {
		return taxWithholdingNetTotal;
	}
	public void setTaxWithholdingNetTotal(BigDecimal taxWithholdingNetTotal) {
		this.taxWithholdingNetTotal = taxWithholdingNetTotal;
	}
	public BigDecimal getBaseTaxWithholdingNetTotal() {
		return baseTaxWithholdingNetTotal;
	}
	public void setBaseTaxWithholdingNetTotal(BigDecimal baseTaxWithholdingNetTotal) {
		this.baseTaxWithholdingNetTotal = baseTaxWithholdingNetTotal;
	}
	public String getSetReserveWarehouse() {
		return setReserveWarehouse;
	}
	public void setSetReserveWarehouse(String setReserveWarehouse) {
		this.setReserveWarehouse = setReserveWarehouse;
	}
	public String getTaxCategory() {
		return taxCategory;
	}
	public void setTaxCategory(String taxCategory) {
		this.taxCategory = taxCategory;
	}
	public String getTaxesAndCharges() {
		return taxesAndCharges;
	}
	public void setTaxesAndCharges(String taxesAndCharges) {
		this.taxesAndCharges = taxesAndCharges;
	}
	public String getShippingRule() {
		return shippingRule;
	}
	public void setShippingRule(String shippingRule) {
		this.shippingRule = shippingRule;
	}
	public String getIncoterm() {
		return incoterm;
	}
	public void setIncoterm(String incoterm) {
		this.incoterm = incoterm;
	}
	public String getNamedPlace() {
		return namedPlace;
	}
	public void setNamedPlace(String namedPlace) {
		this.namedPlace = namedPlace;
	}
	public BigDecimal getBaseTaxesAndChargesAdded() {
		return baseTaxesAndChargesAdded;
	}
	public void setBaseTaxesAndChargesAdded(BigDecimal baseTaxesAndChargesAdded) {
		this.baseTaxesAndChargesAdded = baseTaxesAndChargesAdded;
	}
	public BigDecimal getBaseTaxesAndChargesDeducted() {
		return baseTaxesAndChargesDeducted;
	}
	public void setBaseTaxesAndChargesDeducted(BigDecimal baseTaxesAndChargesDeducted) {
		this.baseTaxesAndChargesDeducted = baseTaxesAndChargesDeducted;
	}
	public BigDecimal getBaseTotalTaxesAndCharges() {
		return baseTotalTaxesAndCharges;
	}
	public void setBaseTotalTaxesAndCharges(BigDecimal baseTotalTaxesAndCharges) {
		this.baseTotalTaxesAndCharges = baseTotalTaxesAndCharges;
	}
	public BigDecimal getTaxesAndChargesAdded() {
		return taxesAndChargesAdded;
	}
	public void setTaxesAndChargesAdded(BigDecimal taxesAndChargesAdded) {
		this.taxesAndChargesAdded = taxesAndChargesAdded;
	}
	public BigDecimal getTaxesAndChargesDeducted() {
		return taxesAndChargesDeducted;
	}
	public void setTaxesAndChargesDeducted(BigDecimal taxesAndChargesDeducted) {
		this.taxesAndChargesDeducted = taxesAndChargesDeducted;
	}
	public BigDecimal getTotalTaxesAndCharges() {
		return totalTaxesAndCharges;
	}
	public void setTotalTaxesAndCharges(BigDecimal totalTaxesAndCharges) {
		this.totalTaxesAndCharges = totalTaxesAndCharges;
	}
	public BigDecimal getBaseGrandTotal() {
		return baseGrandTotal;
	}
	public void setBaseGrandTotal(BigDecimal baseGrandTotal) {
		this.baseGrandTotal = baseGrandTotal;
	}
	public BigDecimal getBaseRoundingAdjustment() {
		return baseRoundingAdjustment;
	}
	public void setBaseRoundingAdjustment(BigDecimal baseRoundingAdjustment) {
		this.baseRoundingAdjustment = baseRoundingAdjustment;
	}
	public String getBaseInWords() {
		return baseInWords;
	}
	public void setBaseInWords(String baseInWords) {
		this.baseInWords = baseInWords;
	}
	public BigDecimal getBaseRoundedTotal() {
		return baseRoundedTotal;
	}
	public void setBaseRoundedTotal(BigDecimal baseRoundedTotal) {
		this.baseRoundedTotal = baseRoundedTotal;
	}
	public BigDecimal getGrandTotal() {
		return grandTotal;
	}
	public void setGrandTotal(BigDecimal grandTotal) {
		this.grandTotal = grandTotal;
	}
	public BigDecimal getRoundingAdjustment() {
		return roundingAdjustment;
	}
	public void setRoundingAdjustment(BigDecimal roundingAdjustment) {
		this.roundingAdjustment = roundingAdjustment;
	}
	public BigDecimal getRoundedTotal() {
		return roundedTotal;
	}
	public void setRoundedTotal(BigDecimal roundedTotal) {
		this.roundedTotal = roundedTotal;
	}
	public int getDisableRoundedTotal() {
		return disableRoundedTotal;
	}
	public void setDisableRoundedTotal(int disableRoundedTotal) {
		this.disableRoundedTotal = disableRoundedTotal;
	}
	public String getInWords() {
		return inWords;
	}
	public void setInWords(String inWords) {
		this.inWords = inWords;
	}
	public BigDecimal getAdvancePaid() {
		return advancePaid;
	}
	public void setAdvancePaid(BigDecimal advancePaid) {
		this.advancePaid = advancePaid;
	}
	public String getApplyDiscountOn() {
		return applyDiscountOn;
	}
	public void setApplyDiscountOn(String applyDiscountOn) {
		this.applyDiscountOn = applyDiscountOn;
	}
	public BigDecimal getBaseDiscountAmount() {
		return baseDiscountAmount;
	}
	public void setBaseDiscountAmount(BigDecimal baseDiscountAmount) {
		this.baseDiscountAmount = baseDiscountAmount;
	}
	public BigDecimal getAdditionalDiscountPercentage() {
		return additionalDiscountPercentage;
	}
	public void setAdditionalDiscountPercentage(BigDecimal additionalDiscountPercentage) {
		this.additionalDiscountPercentage = additionalDiscountPercentage;
	}
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}
	public String getOtherChargesCalculation() {
		return otherChargesCalculation;
	}
	public void setOtherChargesCalculation(String otherChargesCalculation) {
		this.otherChargesCalculation = otherChargesCalculation;
	}
	public String getSupplierAddress() {
		return supplierAddress;
	}
	public void setSupplierAddress(String supplierAddress) {
		this.supplierAddress = supplierAddress;
	}
	public String getAddressDisplay() {
		return addressDisplay;
	}
	public void setAddressDisplay(String addressDisplay) {
		this.addressDisplay = addressDisplay;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public String getContactDisplay() {
		return contactDisplay;
	}
	public void setContactDisplay(String contactDisplay) {
		this.contactDisplay = contactDisplay;
	}
	public String getContactMobile() {
		return contactMobile;
	}
	public void setContactMobile(String contactMobile) {
		this.contactMobile = contactMobile;
	}
	public String getContactEmail() {
		return contactEmail;
	}
	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}
	public String getShippingAddress() {
		return shippingAddress;
	}
	public void setShippingAddress(String shippingAddress) {
		this.shippingAddress = shippingAddress;
	}
	public String getShippingAddressDisplay() {
		return shippingAddressDisplay;
	}
	public void setShippingAddressDisplay(String shippingAddressDisplay) {
		this.shippingAddressDisplay = shippingAddressDisplay;
	}
	public String getBillingAddress() {
		return billingAddress;
	}
	public void setBillingAddress(String billingAddress) {
		this.billingAddress = billingAddress;
	}
	public String getBillingAddressDisplay() {
		return billingAddressDisplay;
	}
	public void setBillingAddressDisplay(String billingAddressDisplay) {
		this.billingAddressDisplay = billingAddressDisplay;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerContactPerson() {
		return customerContactPerson;
	}
	public void setCustomerContactPerson(String customerContactPerson) {
		this.customerContactPerson = customerContactPerson;
	}
	public String getCustomerContactDisplay() {
		return customerContactDisplay;
	}
	public void setCustomerContactDisplay(String customerContactDisplay) {
		this.customerContactDisplay = customerContactDisplay;
	}
	public String getCustomerContactMobile() {
		return customerContactMobile;
	}
	public void setCustomerContactMobile(String customerContactMobile) {
		this.customerContactMobile = customerContactMobile;
	}
	public String getCustomerContactEmail() {
		return customerContactEmail;
	}
	public void setCustomerContactEmail(String customerContactEmail) {
		this.customerContactEmail = customerContactEmail;
	}
	public String getPaymentTermsTemplate() {
		return paymentTermsTemplate;
	}
	public void setPaymentTermsTemplate(String paymentTermsTemplate) {
		this.paymentTermsTemplate = paymentTermsTemplate;
	}
	public String getTcName() {
		return tcName;
	}
	public void setTcName(String tcName) {
		this.tcName = tcName;
	}
	public String getTerms() {
		return terms;
	}
	public void setTerms(String terms) {
		this.terms = terms;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAdvancePaymentStatus() {
		return advancePaymentStatus;
	}
	public void setAdvancePaymentStatus(String advancePaymentStatus) {
		this.advancePaymentStatus = advancePaymentStatus;
	}
	public BigDecimal getPerBilled() {
		return perBilled;
	}
	public void setPerBilled(BigDecimal perBilled) {
		this.perBilled = perBilled;
	}
	public BigDecimal getPerReceived() {
		return perReceived;
	}
	public void setPerReceived(BigDecimal perReceived) {
		this.perReceived = perReceived;
	}
	public String getLetterHead() {
		return letterHead;
	}
	public void setLetterHead(String letterHead) {
		this.letterHead = letterHead;
	}
	public int getGroupSameItems() {
		return groupSameItems;
	}
	public void setGroupSameItems(int groupSameItems) {
		this.groupSameItems = groupSameItems;
	}
	public String getSelectPrintHeading() {
		return selectPrintHeading;
	}
	public void setSelectPrintHeading(String selectPrintHeading) {
		this.selectPrintHeading = selectPrintHeading;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public String getAutoRepeat() {
		return autoRepeat;
	}
	public void setAutoRepeat(String autoRepeat) {
		this.autoRepeat = autoRepeat;
	}
	public int getIsInternalSupplier() {
		return isInternalSupplier;
	}
	public void setIsInternalSupplier(int isInternalSupplier) {
		this.isInternalSupplier = isInternalSupplier;
	}
	public String getRepresentsCompany() {
		return representsCompany;
	}
	public void setRepresentsCompany(String representsCompany) {
		this.representsCompany = representsCompany;
	}
	public String getRefSq() {
		return refSq;
	}
	public void setRefSq(String refSq) {
		this.refSq = refSq;
	}
	public String getPartyAccountCurrency() {
		return partyAccountCurrency;
	}
	public void setPartyAccountCurrency(String partyAccountCurrency) {
		this.partyAccountCurrency = partyAccountCurrency;
	}
	public String getInterCompanyOrderReference() {
		return interCompanyOrderReference;
	}
	public void setInterCompanyOrderReference(String interCompanyOrderReference) {
		this.interCompanyOrderReference = interCompanyOrderReference;
	}
	public int getIsOldSubcontractingFlow() {
		return isOldSubcontractingFlow;
	}
	public void setIsOldSubcontractingFlow(int isOldSubcontractingFlow) {
		this.isOldSubcontractingFlow = isOldSubcontractingFlow;
	}
	public String getUserTags() {
		return userTags;
	}
	public void setUserTags(String userTags) {
		this.userTags = userTags;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getAssign() {
		return assign;
	}
	public void setAssign(String assign) {
		this.assign = assign;
	}
	public String getLikedBy() {
		return likedBy;
	}
	public void setLikedBy(String likedBy) {
		this.likedBy = likedBy;
	}
}
