package jp.co.siam.restapi.controller;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jp.co.siam.restapi.common.ResponseCode;
import jp.co.siam.restapi.common.ResponseResult;
import jp.co.siam.restapi.entity.Code;
import jp.co.siam.restapi.entity.ZipCodeDto;
import jp.co.siam.restapi.service.CodeService;

@RestController
@Api(tags = "code interface")
@RequestMapping("/code")
public class CodeController {

  @Autowired
  CodeService codeService;

   @PostMapping("/list")
   @ApiOperation("list")
    public ResponseResult<Map> getInsuranceContractInfos(@RequestBody Code code) {
	   String chenCode = code.getCodeName();
       List<Code> codes = codeService.getList(code);
       List<Map> maps = codes.stream().sorted(Comparator.comparingInt(Code::getDisplayOrder))
               .map(t->{
                   HashMap toMap = new HashMap();
                   toMap.put("value",t.getValue());
                   toMap.put("text",t.getDisplayText());
                   toMap.put("displayOrder",t.getDisplayOrder());
                   return toMap;
               })
               .collect(Collectors.toList());
        return new ResponseResult(ResponseCode.SUCCESS, "",maps);
    }

    @GetMapping("/zip/{zipcode}")
    public ResponseResult getAddress(@PathVariable("zipcode") String zipCode) {
        ZipCodeDto dto = codeService.request(zipCode);
        return new ResponseResult(ResponseCode.SUCCESS, "",dto);
    }

}
