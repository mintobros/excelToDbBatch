package com.example.reader;


import com.example.model.Product;
import org.apache.poi.ss.usermodel.*;
import org.springframework.batch.item.*;

import java.io.FileInputStream;
import java.util.Iterator;

public class ExcelReader implements ItemReader<Product> {

    private Iterator<Row> rowIterator;

    public ExcelReader(String path) throws Exception {
        Workbook workbook = WorkbookFactory.create(new FileInputStream(path));
        Sheet sheet = workbook.getSheetAt(0);
        rowIterator = sheet.iterator();
        rowIterator.next(); // Skip header
    }

    @Override
    public Product read() {
        if (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Product product = new Product();
            product.setEmpName(row.getCell(0).getStringCellValue());
            product.setSales(row.getCell(1).getNumericCellValue());
            product.setPlace(row.getCell(2).getStringCellValue());
            product.setPrice(row.getCell(3).getNumericCellValue());
            return product;
        }
        return null;
    }
}

