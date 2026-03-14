package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;

import java.util.List;
import java.util.Optional;

public interface InvoiceService {

    Invoice addInvoice(Invoice invoice);

    List<Invoice> getAllInvoices();

    Optional<Invoice> getInvoiceById(String invoiceId);
}
