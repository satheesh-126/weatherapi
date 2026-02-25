package com.satheesh.weatherapi.utils;

import com.satheesh.weatherapi.model.WeatherData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelHelper {

    public static List<WeatherData> excelToWeather(InputStream is) {
        try {
            Workbook workbook = new XSSFWorkbook(is);
            Sheet sheet = workbook.getSheetAt(0);

            Iterator<Row> rows = sheet.iterator();
            List<WeatherData> weatherList = new ArrayList<>();

            rows.next(); 

            while (rows.hasNext()) {
                Row currentRow = rows.next();

                WeatherData weather = new WeatherData();

                weather.setDate(currentRow.getCell(0).getLocalDateTimeCellValue().toLocalDate());
                weather.setTemperature(currentRow.getCell(1).getNumericCellValue());
                weather.setHumidity(currentRow.getCell(2).getNumericCellValue());
                weather.setPressure(currentRow.getCell(3).getNumericCellValue());
                weather.setHeatIndex(currentRow.getCell(4).getNumericCellValue());
                weather.setCondition(currentRow.getCell(5).getStringCellValue());

                weatherList.add(weather);
            }

            workbook.close();
            return weatherList;

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Excel file: " + e.getMessage());
        }
    }
}