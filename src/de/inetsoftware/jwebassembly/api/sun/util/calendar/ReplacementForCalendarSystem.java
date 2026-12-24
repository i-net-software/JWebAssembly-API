/*
 * Copyright 2026 Volker Berlin (i-net software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.inetsoftware.jwebassembly.api.sun.util.calendar;

import java.util.Properties;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class sun.util.calendar.CalendarSystem.
 *
 * @author Volker Berlin
 */
class ReplacementForCalendarSystem {

    /**
     * Replacement for getCalendarProperties() in Java 8. The original code loads the file lib/calendars.properties from
     * the directory of the JRE. The values are needed in the static initializer of java.time.chrono.JapaneseEra and
     * java.time.chrono.HijrahChronology.
     */
    @Replace( "sun/util/calendar/CalendarSystem.getCalendarProperties()Ljava/util/Properties;" )
    static Properties getCalendarProperties() {
        Properties props = new Properties();
        props.setProperty( "calendar.japanese.type", "LocalGregorianCalendar" );
        props.setProperty( "calendar.japanese.eras", "name=Meiji,abbr=M,since=-3218832000000;" //
                        + "name=Taisho,abbr=T,since=-1812153600000;" //
                        + "name=Showa,abbr=S,since=-1357603200000;" //
                        + "name=Heisei,abbr=H,since=600220800000;" //
                        + "name=Reiwa,abbr=R,since=1556668800000" );
        props.setProperty( "calendar.taiwanese.type", "LocalGregorianCalendar" );
        props.setProperty( "calendar.taiwanese.eras", "name=MinGuo,since=-1830384000000" );
        props.setProperty( "calendar.thai-buddhist.type", "LocalGregorianCalendar" );
        props.setProperty( "calendar.thai-buddhist.eras", "name=BuddhistEra,abbr=B.E.,since=-79302585600000" );
        props.setProperty( "calendar.thai-buddhist.year-boundary", "day1=4-1,since=-79302585600000;day1=1-1,since=-915148800000" );
        props.setProperty( "calendar.hijrah.Hijrah-umalqura", "hijrah-config-umalqura.properties" );
        props.setProperty( "calendar.hijrah.Hijrah-umalqura.type", "islamic-umalqura" );
        return props;
    }
}
