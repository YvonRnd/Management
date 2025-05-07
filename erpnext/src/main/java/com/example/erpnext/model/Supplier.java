package com.example.erpnext.model;

import java.util.Date;

public class Supplier {
    private String name;
    private Date creation;
    private Date modified;
    private String modifiedBy;
    private String owner;
    private int docstatus;
    private int idx;
    private String namingSeries;
    private String supplierName;
    private String country;
    private String supplierGroup;
    private String supplierType;
    private int isTransporter;
    private String image;
    private String defaultCurrency;
    private String defaultBankAccount;
    private String defaultPriceList;
    private int isInternalSupplier;
    private String representsCompany;
    private String supplierDetails;
    private String website;
    private String language;
    private String taxId;
    private String taxCategory;
    private String taxWithholdingCategory;
    private String supplierPrimaryAddress;
    private String primaryAddress;
    private String supplierPrimaryContact;
    private String mobileNo;
    private String emailId;
    private String paymentTerms;
    private int allowPurchaseInvoiceCreationWithoutPurchaseOrder;
    private int allowPurchaseInvoiceCreationWithoutPurchaseReceipt;
    private int isFrozen;
    private int disabled;
    private int warnRfqs;
    private int warnPos;
    private int preventRfqs;
    private int preventPos;
    private int onHold;
    private String holdType;
    private Date releaseDate;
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
	public String getNamingSeries() {
		return namingSeries;
	}
	public void setNamingSeries(String namingSeries) {
		this.namingSeries = namingSeries;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getSupplierGroup() {
		return supplierGroup;
	}
	public void setSupplierGroup(String supplierGroup) {
		this.supplierGroup = supplierGroup;
	}
	public String getSupplierType() {
		return supplierType;
	}
	public void setSupplierType(String supplierType) {
		this.supplierType = supplierType;
	}
	public int getIsTransporter() {
		return isTransporter;
	}
	public void setIsTransporter(int isTransporter) {
		this.isTransporter = isTransporter;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getDefaultCurrency() {
		return defaultCurrency;
	}
	public void setDefaultCurrency(String defaultCurrency) {
		this.defaultCurrency = defaultCurrency;
	}
	public String getDefaultBankAccount() {
		return defaultBankAccount;
	}
	public void setDefaultBankAccount(String defaultBankAccount) {
		this.defaultBankAccount = defaultBankAccount;
	}
	public String getDefaultPriceList() {
		return defaultPriceList;
	}
	public void setDefaultPriceList(String defaultPriceList) {
		this.defaultPriceList = defaultPriceList;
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
	public String getSupplierDetails() {
		return supplierDetails;
	}
	public void setSupplierDetails(String supplierDetails) {
		this.supplierDetails = supplierDetails;
	}
	public String getWebsite() {
		return website;
	}
	public void setWebsite(String website) {
		this.website = website;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getTaxId() {
		return taxId;
	}
	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}
	public String getTaxCategory() {
		return taxCategory;
	}
	public void setTaxCategory(String taxCategory) {
		this.taxCategory = taxCategory;
	}
	public String getTaxWithholdingCategory() {
		return taxWithholdingCategory;
	}
	public void setTaxWithholdingCategory(String taxWithholdingCategory) {
		this.taxWithholdingCategory = taxWithholdingCategory;
	}
	public String getSupplierPrimaryAddress() {
		return supplierPrimaryAddress;
	}
	public void setSupplierPrimaryAddress(String supplierPrimaryAddress) {
		this.supplierPrimaryAddress = supplierPrimaryAddress;
	}
	public String getPrimaryAddress() {
		return primaryAddress;
	}
	public void setPrimaryAddress(String primaryAddress) {
		this.primaryAddress = primaryAddress;
	}
	public String getSupplierPrimaryContact() {
		return supplierPrimaryContact;
	}
	public void setSupplierPrimaryContact(String supplierPrimaryContact) {
		this.supplierPrimaryContact = supplierPrimaryContact;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPaymentTerms() {
		return paymentTerms;
	}
	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	public int getAllowPurchaseInvoiceCreationWithoutPurchaseOrder() {
		return allowPurchaseInvoiceCreationWithoutPurchaseOrder;
	}
	public void setAllowPurchaseInvoiceCreationWithoutPurchaseOrder(int allowPurchaseInvoiceCreationWithoutPurchaseOrder) {
		this.allowPurchaseInvoiceCreationWithoutPurchaseOrder = allowPurchaseInvoiceCreationWithoutPurchaseOrder;
	}
	public int getAllowPurchaseInvoiceCreationWithoutPurchaseReceipt() {
		return allowPurchaseInvoiceCreationWithoutPurchaseReceipt;
	}
	public void setAllowPurchaseInvoiceCreationWithoutPurchaseReceipt(
			int allowPurchaseInvoiceCreationWithoutPurchaseReceipt) {
		this.allowPurchaseInvoiceCreationWithoutPurchaseReceipt = allowPurchaseInvoiceCreationWithoutPurchaseReceipt;
	}
	public int getIsFrozen() {
		return isFrozen;
	}
	public void setIsFrozen(int isFrozen) {
		this.isFrozen = isFrozen;
	}
	public int getDisabled() {
		return disabled;
	}
	public void setDisabled(int disabled) {
		this.disabled = disabled;
	}
	public int getWarnRfqs() {
		return warnRfqs;
	}
	public void setWarnRfqs(int warnRfqs) {
		this.warnRfqs = warnRfqs;
	}
	public int getWarnPos() {
		return warnPos;
	}
	public void setWarnPos(int warnPos) {
		this.warnPos = warnPos;
	}
	public int getPreventRfqs() {
		return preventRfqs;
	}
	public void setPreventRfqs(int preventRfqs) {
		this.preventRfqs = preventRfqs;
	}
	public int getPreventPos() {
		return preventPos;
	}
	public void setPreventPos(int preventPos) {
		this.preventPos = preventPos;
	}
	public int getOnHold() {
		return onHold;
	}
	public void setOnHold(int onHold) {
		this.onHold = onHold;
	}
	public String getHoldType() {
		return holdType;
	}
	public void setHoldType(String holdType) {
		this.holdType = holdType;
	}
	public Date getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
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

    // Getters and Setters (à générer automatiquement avec ton IDE)
}

