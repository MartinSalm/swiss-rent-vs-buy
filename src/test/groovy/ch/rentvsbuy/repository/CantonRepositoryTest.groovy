package ch.rentvsbuy.repository

import ch.rentvsbuy.TestcontainersConfiguration
import ch.rentvsbuy.model.reference.Canton
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import spock.lang.Specification

@Import(TestcontainersConfiguration)
@SpringBootTest
class CantonRepositoryTest extends Specification {

    @Autowired
    CantonRepository cantonRepository

    def "lists only the cantons that have purchase costs"() {
        expect:
        cantonRepository.findWithNotaryScale() == [
                new Canton("AG", "Aargau"), new Canton("AR", "Appenzell Ausserrhoden"), new Canton("AI", "Appenzell Innerrhoden"),
                new Canton("BL", "Basel-Landschaft"), new Canton("BS", "Basel-Stadt"), new Canton("BE", "Bern"),
                new Canton("FR", "Fribourg"), new Canton("GE", "Genève"), new Canton("GL", "Glarus"),
                new Canton("GR", "Graubünden"), new Canton("JU", "Jura"), new Canton("LU", "Luzern"),
                new Canton("NE", "Neuchâtel"), new Canton("NW", "Nidwalden"), new Canton("OW", "Obwalden"),
                new Canton("SH", "Schaffhausen"), new Canton("SZ", "Schwyz"), new Canton("SO", "Solothurn"),
                new Canton("SG", "St. Gallen"), new Canton("TG", "Thurgau"), new Canton("TI", "Ticino"),
                new Canton("UR", "Uri"), new Canton("VS", "Valais"), new Canton("VD", "Vaud"),
                new Canton("ZG", "Zug"), new Canton("ZH", "Zürich")]
    }

    def "canton #cantonCode exists: #exists"() {
        expect:
        cantonRepository.existsByCode(cantonCode) == exists

        where:
        cantonCode || exists
        "VD"       || true
        "XX"       || false
    }

}
