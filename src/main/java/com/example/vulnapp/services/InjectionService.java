package com.example.vulnapp.services;

import com.example.vulnapp.models.DatabaseModel;
import com.example.vulnapp.utils.CommandHelper;
import com.example.vulnapp.processors.ReportProcessor;
import com.example.vulnapp.validators.InputValidator;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class InjectionService {
    private final DatabaseModel dbModel = new DatabaseModel();
    private final CommandHelper commandHelper = new CommandHelper();
    private final ReportProcessor reportProcessor = new ReportProcessor();
    private final InputValidator validator = new InputValidator();

    public Object searchDatabase(String query) {
        return dbModel.executeQuery(query);
    }

    public Object processCommandRequest(String commandData, Map<String, Object> options) {
        Map<String, Object> validatedOptions = validator.validateOptions(options);
        Map<String, Object> preparedCommand = commandHelper.prepareCommand(commandData, validatedOptions);
        return commandHelper.executeSystemCommand(preparedCommand);
    }

    public Object initiateReportGeneration(Map<String, Object> params) {
        Map<String, Object> validatedParams = validator.validateReportParams(params);
        String templateData = reportProcessor.loadTemplate(validatedParams);
        Map<String, Object> queryResult = reportProcessor.buildQuery(templateData, validatedParams);
        return dbModel.executeComplexQuery(queryResult);
    }
}
