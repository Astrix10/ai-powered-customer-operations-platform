"""Deterministic baseline classifier; replace behind this interface with an LLM provider."""
def classify_request(subject: str, description: str) -> dict:
    text = f"{subject} {description}".lower()
    rules = [(('refund','charge','payment','invoice'),'BILLING'),(('login','password','access','account'),'ACCOUNT_ACCESS'),(('bug','error','crash','not working'),'TECHNICAL_SUPPORT'),(('cancel','subscription','plan'),'SUBSCRIPTION')]
    category = next((name for words,name in rules if any(word in text for word in words)), 'GENERAL')
    urgent = any(word in text for word in ('urgent','outage','cannot access','data loss'))
    return {'category':category,'priority':'HIGH' if urgent else 'MEDIUM','sentiment':'NEGATIVE' if any(w in text for w in ('angry','frustrated','terrible','unacceptable')) else 'NEUTRAL','recommendedActions':['Review customer context','Retrieve relevant knowledge','Prepare a response for human approval'],'requiresHumanApproval':True,'model':'rules-baseline-v1'}
