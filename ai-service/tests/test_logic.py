from app.logic import classify_request
def test_billing_classification():
    result=classify_request('Refund request','I was charged twice.')
    assert result['category']=='BILLING' and result['requiresHumanApproval'] is True
def test_urgent_priority():
    assert classify_request('Service outage','Urgent: users cannot access the account.')['priority']=='HIGH'
