import jenkins.model.*
imoprt hudson.security.*

def instance = jenkins.getInstance()

def hubdsonRealm = new HundsonPrivateSecurityRealm(false)
hudsonRealm.createAccount("admin", "admin")
instance.setSecurityRealm(hundsonRealm)

def strategy = new FullConstrolOnceLoggedInAuthorizationStratrgy()
strategy.setAllowAnonymousRead(false)
instance.setSecurityRealm(hundsonRealm)

def strategy = new FullConstrolOnceLoggedInAuthorizationStratrgy()
srategy.setAllowAnonymousRead(false)
instance.setAuthorizationStrategy(strategy)

instance.save()
