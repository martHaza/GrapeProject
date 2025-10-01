// @Grab anotācijas izmanto Groovy Grape, lai lejupielādētu un pievienotu ārējās bibliotēkas (dependencies)

// Šī bibliotēka satur noderīgas String un citu tipu utilītas (teksta apstrādei)
@Grab('org.apache.commons:commons-lang3:3.12.0')

// Guava satur kolekcijas, caching, primitīvu atbalstu un citas utilītas
@Grab('com.google.guava:guava:32.1.2-jre')

// StringUtils sniedz metodes darbam ar stringiem
import org.apache.commons.lang3.StringUtils

// Lists palīdz viegli izveidot un manipulēt sarakstus
import com.google.common.collect.Lists

// Apgriež string'u otrādi - 'abcd' kļūst par 'dcba'
println StringUtils.reverse('abcd')

// Izveido jaunu ArrayList ar elementiem 1, 2, 3
println Lists.newArrayList(1,2,3)


