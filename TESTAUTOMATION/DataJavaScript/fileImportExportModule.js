import {generateRandomString} from './randomString.js';
function createRequestBody() {

    return  {
        "mode": "ADD",
        "offerPromotionModel": {
            "isParent": 1,
            "familyName": "Item - Disc %",
            "familyId": 5,
            "verticalName": "SUPER MARKET",
            "familyType": "Dis %",
            "familyDesc": "Buy X and Y and get N % discount offer on X",
            "offerName":  generateRandomString(5),
            "offerTypeId": 1,
            "applySpan": 1,
            "itemUomWiseOffer": 0,
            "offerOnEachItem": 0,
            "offerOnMrp": 0,
            "batchWiseOffer": 0,
            "blockSalesReturn": 0,
            "allowMaxQuantity": 0,
            "smsDesc": "",
            "productPackType": 1,
            "offerPackType": 1,
            "schemeType": 1,
            "offerNature": 1
        },
        "offerBillGridModel": {
            "offerExtraQty": 0,
            "offerExtraCondition": 1
        },
        "offerScheduleGetModel": {
            "offerPeriod": 1,
            "happyDays": 0,
            "happyHours": 0,
            "offerForFirstNCustomers": 0,
            "nCustomers": 0,
            "customerType": 0,
            "everyNBill": 0,
            "offerOnNextShopping": 0,
            "isCustCatOff": 0,
            "applyForCust": 0,
            "overrideOffer": 0,
            "custSpecificOffer": 0,
            "loyaltySlab": 0,
            "happyDates": 0,
            "offerSalesPeriod": 0,
            "offerToDate": "2024-07-26 18:15:13",
            "offerFromDate": "2024-07-25 18:15:13",
            "salesPeriodMin": "2024-07-24T12:45:13.750Z",
            "salesPeriodFrom": "",
            "salesPeriodTo": "",
            "loyaltyPoint": 0,
            "happyDayDetails": [
                {
                    "dayNumber": 1,
                    "dayName": "Sunday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 2,
                    "dayName": "Monday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 3,
                    "dayName": "Tuesday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 4,
                    "dayName": "Wednesday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 5,
                    "dayName": "Thursday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 6,
                    "dayName": "Friday",
                    "dayStatus": 0
                },
                {
                    "dayNumber": 7,
                    "dayName": "Saturday",
                    "dayStatus": 0
                }
            ],
            "happyHourDetails": [
                {
                    "happyHourFrom": "00:00",
                    "happyHourTo": "00:00",
                    "uniqueIndex": 0
                }
            ],
            "happyHourUniqueIndex": 0,
            "customerTypeDetails": [
                {
                    "customerTypeId": 0,
                    "isApplicable": 0,
                    "customerTypeName": "DEFAULT"
                },
                {
                    "customerTypeId": 1,
                    "isApplicable": 0,
                    "customerTypeName": "Normal"
                },
                {
                    "customerTypeId": 3,
                    "isApplicable": 0,
                    "customerTypeName": "AAA"
                },
                {
                    "customerTypeId": 8,
                    "isApplicable": 0,
                    "customerTypeName": "CUST TYPE RE"
                }
            ],
            "everyNBillDetails": [
                {
                    "nBillNumber": 0,
                    "onEvery": 0
                }
            ],
            "startDay": 0,
            "endDay": 0
        },
        "offerOutletSpecificHdrModel": {
            "offerOutletSpecificModels": [
                {
                    "outletId": 101,
                    "outletName": "ARUN SUPERMARKET",
                    "confirmation": 1,
                    "status": 1,
                    "sendOutlet": 1,
                    "areaName": "NA",
                    "vatAreaName": "CHENNAI",
                    "toolsConfig": "r6834"
                },
                {
                    "outletId": 102,
                    "outletName": "DHEVA SUPERMARKET",
                    "confirmation": 1,
                    "status": 1,
                    "sendOutlet": 1,
                    "areaName": "NA",
                    "vatAreaName": "CHENNAI",
                    "toolsConfig": "tools31"
                }
            ]
        },
        "offerProductsRequestModel": {
            "offerProductRequestModels": [
                {
                    "slNo": 1,
                    "offerFor": 1,
                    "offerBasedOn": 1,
                    "offerCondition": 1,
                    "offerValueFrom": 132,
                    "offerValueTo": 132,
                    "exception": 0,
                    "offerProducts": [
                        {
                            "code": 105,
                            "catId": "",
                            "convCode": "",
                            "convType": "",
                            "convFactor": "",
                            "batchNo": ""
                        }
                    ]
                },
                {
                    "slNo": 2,
                    "offerFor": 1,
                    "offerBasedOn": 1,
                    "offerCondition": 1,
                    "offerValueFrom": 150,
                    "offerValueTo": 150,
                    "exception": 0,
                    "offerProducts": [
                        {
                            "code": 106,
                            "catId": "",
                            "convCode": "",
                            "convType": "",
                            "convFactor": "",
                            "batchNo": ""
                        }
                    ]
                }
            ]
        },
        "offerIssuesRequestModel": {
            "offerIssueRequestModels": [
                {
                    "slNo": 1,
                    "offerFor": 1,
                    "offerType": 1,
                    "offerValue": 123,
                    "offerApplyTo": 1,
                    "offerApplyToValue": "",
                    "offerIssues": [
                        {
                            "code": 105,
                            "catId": "",
                            "convCode": "",
                            "convType": "",
                            "convFactor": "",
                            "batchNo": ""
                        }
                    ]
                }
            ]
        },
        "offerCustomersHdrModel": {
            "offerCustomersModels": []
        },
        "offerCustCatHdrModel": {
            "offerCustCatModels": []
        }
    }

}

const axios = require('axios');

async function sendPostRequests(iterations) {
    for (let i = 0; i < iterations; i++) {
        const requestBody = createRequestBody();
        try {
            const response = await axios.post('https://api.example.com/endpoint', requestBody, {
                headers: {
                    'Content-Type': 'application/json'
                }
            });
            console.log(`Iteration ${i + 1}:`, response.data);
        } catch (error) {
            console.error(`Iteration ${i + 1} Error:`, error);
        }
    }
}

sendPostRequests(5); // Send 5 requests with different random values
